package com.vknxworks.beamctrl.data

import com.vknxworks.beamctrl.data.crypto.DataKeyStore
import com.vknxworks.beamctrl.data.crypto.Kept
import com.vknxworks.beamctrl.data.crypto.KeptFile
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.serialization.Serializable
import java.io.File
import java.util.UUID

/** How long a change that can't be saved is tried again: for a day, as long as the app runs. */
internal val KEEP_TRYING: List<Long> = listOf(300L, 1_000L, 4_000L, 15_000L, 60_000L) + List(288) { 300_000L }

/** One step of a macro: press [buttonId] on [remoteId], then wait [delayMs] before the next step. */
@Serializable
data class MacroStep(val remoteId: String, val buttonId: String, val delayMs: Int = 500)

/** A named series of button presses on one or more remotes ("Watch TV": TV on, soundbar on, input). */
@Serializable
data class Macro(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val steps: List<MacroStep> = emptyList(),
    val created: Long = System.currentTimeMillis(),
)

/** A sleep timer: press [buttonId] on [remoteId] at [at] (milliseconds since 1970). */
@Serializable
data class SleepTimer(val remoteId: String, val buttonId: String, val at: Long)

/** Everything BeamCtrl keeps besides the remotes themselves. */
@Serializable
data class Extras(val macros: List<Macro> = emptyList(), val sleep: SleepTimer? = null)

object MacroLimits {
    const val MAX_MACROS = 200
    const val MAX_STEPS = 50
    const val MAX_DELAY_MS = 10_000
    val DELAYS_MS = listOf(0, 300, 500, 1_000, 2_000, 3_000, 5_000, 10_000)
}

/**
 * Macros and the sleep timer, kept in `extras.json` in the app's private storage and encrypted at rest exactly
 * like the remotes ([RemoteRepository]).
 */
class ExtrasRepository(filesDir: File, scope: CoroutineScope, keys: DataKeyStore, onNotSaved: () -> Unit) {
    private val _extras = MutableStateFlow(Extras())
    val extras: StateFlow<Extras> = _extras

    private val kept = Kept(file(filesDir, keys), Extras(), keys, scope, onChange = { _extras.value = it }, onNotSaved = onNotSaved, retries = KEEP_TRYING)
    val ready: StateFlow<Boolean> = kept.ready

    /**
     * The saved macros and sleep timer are encrypted and can't be opened (the key in the phone's secure storage is gone or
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

    fun macro(id: String): Macro? = _extras.value.macros.firstOrNull { it.id == id }

    fun addMacro(macro: Macro) = change { it.copy(macros = (it.macros + macro).take(MacroLimits.MAX_MACROS)) }

    fun updateMacro(id: String, transform: (Macro) -> Macro) = change { e ->
        e.copy(macros = e.macros.map { if (it.id == id) transform(it) else it })
    }

    fun deleteMacro(id: String) = change { e -> e.copy(macros = e.macros.filterNot { it.id == id }) }

    fun setSleep(timer: SleepTimer?) = change { it.copy(sleep = timer) }

    /** Removes steps for remotes or buttons that are gone, and the sleep timer of a remote that's gone. */
    fun dropMissing(remotes: List<Remote>) {
        val buttons = remotes.associate { r -> r.id to r.buttons.map { it.id }.toSet() }
        val e = _extras.value
        val macros = e.macros.map { m -> m.copy(steps = m.steps.filter { s -> buttons[s.remoteId]?.contains(s.buttonId) == true }) }
        val sleep = e.sleep?.takeIf { s -> buttons[s.remoteId]?.contains(s.buttonId) == true }
        if (macros != e.macros || sleep != e.sleep) change { it.copy(macros = macros, sleep = sleep) }
    }

    /** "Restore from a file": the macros from a backup replace every macro here. */
    fun replaceMacros(macros: List<Macro>) = change { it.copy(macros = macros) }

    private fun change(transform: (Extras) -> Extras) = kept.post(transform)

    companion object {
        internal fun file(dir: File, keys: DataKeyStore) = KeptFile(
            dir, "extras.json", keys, Extras(),
            decode = { RemoteRepository.json.decodeFromString(Extras.serializer(), it) },
            encode = { RemoteRepository.json.encodeToString(Extras.serializer(), it) },
            // A sleep timer from back then is long over.
            merge = { now, older -> now.copy(macros = now.macros + older.macros.filter { o -> now.macros.none { it.id == o.id } }) },
        )
    }
}
