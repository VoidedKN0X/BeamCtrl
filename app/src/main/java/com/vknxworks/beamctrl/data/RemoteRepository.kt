package com.vknxworks.beamctrl.data

import android.content.Context
import com.vknxworks.beamctrl.R
import com.vknxworks.beamctrl.data.crypto.DataKeyStore
import com.vknxworks.beamctrl.data.crypto.Kept
import com.vknxworks.beamctrl.data.crypto.KeptFile
import com.vknxworks.beamctrl.ir.encode
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json
import java.io.File
import java.io.InputStream
import java.util.UUID

/**
 * Saved remotes, kept in one JSON file in the app's private storage.
 *
 * The file is encrypted at rest with the app's data key and never written unencrypted ([KeptFile], [Kept]). Without a
 * key, changes are only kept in memory; [onNotSaved] says so.
 */
class RemoteRepository(context: Context, scope: CoroutineScope, keys: DataKeyStore, onNotSaved: () -> Unit) {
    private val appContext: Context = context.applicationContext

    /** The name for a remote whose name is empty. */
    private val unnamed: String = context.getString(R.string.remote_unnamed)

    private val _remotes = MutableStateFlow<List<Remote>>(emptyList())
    val remotes: StateFlow<List<Remote>> = _remotes

    private val kept = Kept(file(context.filesDir, keys), emptyList(), keys, scope, onChange = { _remotes.value = it }, onNotSaved = onNotSaved, retries = KEEP_TRYING)
    val ready: StateFlow<Boolean> = kept.ready

    /**
     * The saved remotes are encrypted and can't be opened (the key in the phone's secure storage is gone or
     * changed, or the file is damaged). The file is left exactly as it is, nothing is written while this is
     * true, and the app shows what happened instead of an empty list.
     */
    val unreadable: StateFlow<Boolean> = kept.unreadable
    val mayStartEmpty: StateFlow<Boolean> = kept.mayStartEmpty

    /** Earlier ones that can't be opened are there still, and may come back. */
    val aside: StateFlow<Boolean> = kept.aside

    init {
        kept.start()
    }

    /** Tries to open the file again, after [unreadable]. */
    fun retry() = kept.retry()

    /** Keeps what can't be opened aside and starts empty. False: that didn't work, nothing changed. */
    suspend fun startEmpty(): Boolean = kept.startEmpty()

    fun get(id: String): Remote? = _remotes.value.firstOrNull { it.id == id }

    fun add(remote: Remote): Remote {
        val clean = sanitize(remote, _remotes.value.map { it.id }.toSet())
        val named = clean.copy(name = uniqueName(clean.name))
        change { it + named }
        return named
    }

    fun update(id: String, transform: (Remote) -> Remote) = change { list ->
        list.map { if (it.id == id) transform(it) else it }
    }

    fun delete(id: String) = change { list -> list.filterNot { it.id == id } }

    /** Air conditioners: remembers the state [button] sets as the remote's current state. Only once its code was really sent. */
    fun recordAc(id: String, button: RemoteButton) {
        val state = acStateOf(button) ?: return
        if (get(id)?.type != DeviceType.AC) return
        val now = System.currentTimeMillis()
        update(id) { if (it.type == DeviceType.AC) it.copy(acState = state, acStateAt = now) else it }
    }

    fun markUsed(id: String) {
        // Not worth a disk write on every press: only when it changes the order on the list.
        val now = System.currentTimeMillis()
        val r = get(id) ?: return
        if (now - r.lastUsed > 60_000) update(id) { it.copy(lastUsed = now) }
    }

    fun uniqueName(base: String): String {
        val names = _remotes.value.map { it.name.lowercase() }.toSet()
        if (base.lowercase() !in names) return base
        var n = 2
        while (appContext.getString(R.string.name_numbered, base, n).lowercase() in names) n++
        return appContext.getString(R.string.name_numbered, base, n)
    }

    /** "Restore from a file": replaces every remote with [restored], already checked by [BackupFile.read]. */
    fun replaceAll(restored: List<Remote>) = change { restored }

    /** Never over remotes that couldn't be opened: they stay on disk until they open again or you start empty. */
    private fun change(transform: (List<Remote>) -> List<Remote>) = kept.post(transform)

    /**
     * Makes a remote from a file safe to keep: one-line names of a sane length, a bounded number of
     * buttons, only codes the blaster can send, and ids that don't clash with [takenIds] or each other.
     */
    private fun sanitize(remote: Remote, takenIds: Set<String>): Remote {
        val buttonIds = mutableSetOf<String>()
        val buttons = remote.buttons.asSequence()
            .take(MAX_BUTTONS)
            .filter { b -> runCatching { b.code.encode() }.isSuccess }
            .map { b ->
                val id = b.id.takeIf { it.isSaneId() && it !in buttonIds } ?: UUID.randomUUID().toString()
                buttonIds += id
                b.copy(id = id, label = b.label.clean(MAX_LABEL), ac = b.ac?.takeIf { a -> a.temperature == null || a.temperature in AcState.MIN_TEMP..AcState.MAX_TEMP })
            }
            .toList()
        return remote.copy(
            id = remote.id.takeIf { it.isSaneId() && it !in takenIds } ?: UUID.randomUUID().toString(),
            name = remote.name.clean(MAX_NAME).ifEmpty { unnamed },
            brand = remote.brand?.clean(MAX_NAME)?.ifEmpty { null },
            room = remote.room?.clean(MAX_NAME)?.ifEmpty { null },
            gridColumns = remote.gridColumns.coerceIn(2, 4),
            buttons = buttons,
        )
    }

    private fun String.clean(max: Int): String = filterNot { it.isISOControl() }.trim().take(max).trim()

    private fun String.isSaneId(): Boolean = length in 1..64 && all { it.isLetterOrDigit() || it == '-' }

    companion object {
        /** Bigger files than this are refused before they're read into memory. */
        const val MAX_IMPORT_BYTES = 4L * 1024 * 1024
        private const val MAX_BUTTONS = BackupFile.MAX_BUTTONS
        private const val MAX_NAME = BackupFile.MAX_NAME
        private const val MAX_LABEL = BackupFile.MAX_LABEL

        private val listSerializer = ListSerializer(Remote.serializer())

        internal fun file(dir: File, keys: DataKeyStore) = KeptFile(
            dir, "remotes.json", keys, emptyList(),
            decode = { json.decodeFromString(listSerializer, it) },
            encode = { json.encodeToString(listSerializer, it) },
            merge = { now, older -> now + older.filter { o -> now.none { it.id == o.id } } },
        )

        val json = Json {
            ignoreUnknownKeys = true
            encodeDefaults = true
            prettyPrint = false
        }
    }
}

/** Reads at most [maxBytes] as UTF-8 text; a longer stream fails with [FileTooBigException] instead of filling memory. */
fun InputStream.readTextCapped(maxBytes: Long = RemoteRepository.MAX_IMPORT_BYTES): String {
    val out = java.io.ByteArrayOutputStream()
    val buf = ByteArray(16 * 1024)
    var total = 0L
    while (true) {
        val n = read(buf)
        if (n < 0) break
        total += n
        if (total > maxBytes) throw FileTooBigException()
        out.write(buf, 0, n)
    }
    return out.toByteArray().decodeToString()
}

class FileTooBigException : java.io.IOException("That file is too big")
