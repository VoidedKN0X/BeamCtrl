package com.vknxworks.beamctrl.ui.remote

import android.app.Activity
import androidx.compose.foundation.layout.heightIn
import com.vknxworks.beamctrl.R
import androidx.compose.ui.res.stringResource
import android.view.WindowManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bedtime
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.MeetingRoom
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.DriveFileRenameOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.FileDownload
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.vknxworks.beamctrl.container
import com.vknxworks.beamctrl.data.AcAsked
import com.vknxworks.beamctrl.data.DeviceType
import com.vknxworks.beamctrl.data.KeyRole
import com.vknxworks.beamctrl.data.LayoutKind
import com.vknxworks.beamctrl.data.RemoteButton
import com.vknxworks.beamctrl.data.acStateOf
import com.vknxworks.beamctrl.ir.FlipperIr
import com.vknxworks.beamctrl.ui.components.ChoiceSheet
import com.vknxworks.beamctrl.ui.components.ConfirmDialog
import com.vknxworks.beamctrl.ui.components.MessageView
import com.vknxworks.beamctrl.ui.components.NameDialog
import com.vknxworks.beamctrl.ui.components.ScreenTopBar
import com.vknxworks.beamctrl.ui.components.CtrlSquareButton
import com.vknxworks.beamctrl.ui.components.CtrlDropdownMenu
import com.vknxworks.beamctrl.ui.components.CtrlMenuItem
import com.vknxworks.beamctrl.ui.components.WarningCard
import com.vknxworks.beamctrl.ui.theme.CtrlColors
import com.vknxworks.beamctrl.ui.theme.CtrlShapes
import com.vknxworks.beamctrl.ui.nav.LocalNavigator
import com.vknxworks.beamctrl.ui.theme.Gutter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Which button the editor is open for. */
private data class EditTarget(val button: RemoteButton?, val role: KeyRole?)

@Composable
fun RemoteScreen(id: String, startEditing: Boolean) {
    val context = LocalContext.current
    val texts = LocalResources.current
    val c = context.container
    val nav = LocalNavigator.current
    val scope = rememberCoroutineScope()
    val remotes by c.remotes.remotes.collectAsStateWithLifecycle()
    val settings by c.settings.settings.collectAsStateWithLifecycle()
    val remote = remotes.firstOrNull { it.id == id }

    var editing by remember { mutableStateOf(startEditing) }
    var editTarget by remember { mutableStateOf<EditTarget?>(null) }
    var menu by remember { mutableStateOf(false) }
    var renaming by remember { mutableStateOf(false) }
    var pickingType by remember { mutableStateOf(false) }
    var confirmDelete by remember { mutableStateOf(false) }
    var layoutSheet by remember { mutableStateOf(false) }
    var sleepSheet by remember { mutableStateOf(false) }
    var roomSheet by remember { mutableStateOf(false) }

    val exportIr = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/octet-stream")) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        c.appScope.launch(Dispatchers.Main) {
            // Android may have ended BeamCtrl behind its file page: the remotes are opened a moment later then.
            val r = if (c.opened()) c.remotes.get(id) else null
            if (r == null) {
                withContext(Dispatchers.IO) { com.vknxworks.beamctrl.data.ChosenFile.deleteIfEmpty(context.contentResolver, uri) }
                Toast.makeText(context, texts.getString(R.string.export_failed), Toast.LENGTH_SHORT).show()
                return@launch
            }
            val ok = withContext(Dispatchers.IO) {
                runCatching {
                    val text = FlipperIr.write(r).toByteArray()
                    com.vknxworks.beamctrl.data.ChosenFile.write(context.contentResolver, uri) { it.write(text) }
                }.isSuccess
            }
            // Nothing got as far as the file: a new one is still empty then.
            if (!ok) withContext(Dispatchers.IO) { com.vknxworks.beamctrl.data.ChosenFile.deleteIfEmpty(context.contentResolver, uri) }
            Toast.makeText(context, if (ok) texts.getString(R.string.export_saved, r.name) else texts.getString(R.string.export_failed), Toast.LENGTH_SHORT).show()
        }
    }

    // Keep the screen awake while a remote is open, if asked to.
    if (settings.keepScreenOn) {
        DisposableEffect(Unit) {
            val window = (context as? Activity)?.window
            window?.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            onDispose { window?.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON) }
        }
    }

    if (remote == null) {
        // Deleted (or never existed): nothing to show.
        LaunchedEffect(Unit) { nav.back() }
        return
    }

    val asked = remember(id) { AcAsked() }
    val onPress = { button: RemoteButton ->
        c.remotes.markUsed(id)
        val turn = if (c.remotes.get(id)?.type == DeviceType.AC && c.blaster.available) acStateOf(button)?.let(asked::ask) else null
        val done = { sent: Boolean ->
            if (sent) c.remotes.recordAc(id, button)
            if (turn != null) asked.done(turn)
        }
        done
    }
    val host = KeyHost(
        editing = editing,
        holdToRepeat = settings.holdToRepeat,
        haptics = settings.haptics,
        onEdit = { button, role -> editTarget = EditTarget(button, role) },
        onPress = onPress,
    )

    // The phone's volume keys press this remote's Volume up and down (Settings > Volume keys), not while editing.
    val volUp = remote.button(KeyRole.VOL_UP)
    val volDown = remote.button(KeyRole.VOL_DOWN)
    val volumeKeysOn = settings.volumeKeys && !editing && (volUp != null || volDown != null)
    DisposableEffect(volumeKeysOn, volUp, volDown, settings.holdToRepeat) {
        var held: com.vknxworks.beamctrl.ir.Press? = null
        val handler: (android.view.KeyEvent) -> Boolean = handler@{ event ->
            val b = (if (event.keyCode == android.view.KeyEvent.KEYCODE_VOLUME_UP) volUp else volDown) ?: return@handler false
            // Not while a PIN screen covers the remote.
            if (com.vknxworks.beamctrl.ui.lock.AppLock.request != null) return@handler false
            when (event.action) {
                android.view.KeyEvent.ACTION_DOWN -> if (event.repeatCount == 0) {
                    held?.release()
                    held = c.blaster.press(b.code, settings.holdToRepeat)
                    c.remotes.markUsed(id)
                }
                android.view.KeyEvent.ACTION_UP -> {
                    held?.release()
                    held = null
                }
            }
            true
        }
        if (volumeKeysOn) VolumeKeys.handler = handler
        onDispose {
            held?.release()
            if (VolumeKeys.handler === handler) VolumeKeys.handler = null
        }
    }

    Column(Modifier.fillMaxSize()) {
        ScreenTopBar(remote.name) {
            BeamLight()
            if (editing) {
                // Done: a small accent button while editing.
                Row(
                    Modifier
                        .height(44.dp)
                        .clip(CtrlShapes.Control)
                        .background(CtrlColors.Accent)
                        .clickable(role = Role.Button) { editing = false }
                        .padding(horizontal = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    // With large text the word left the remote's name three letters a line: the check mark alone, and the word for a screen reader.
                    val word = LocalDensity.current.fontScale < 1.3f
                    Icon(Icons.Outlined.Check, if (word) null else stringResource(R.string.done), Modifier.size(18.dp), tint = CtrlColors.OnAccent)
                    if (word) {
                        Spacer(Modifier.width(6.dp))
                        Text(stringResource(R.string.done), style = MaterialTheme.typography.labelLarge, color = CtrlColors.OnAccent)
                    }
                }
            } else {
                CtrlSquareButton(Icons.Outlined.Edit, stringResource(R.string.edit_buttons), onClick = { editing = true })
            }
            Box {
                CtrlSquareButton(Icons.Outlined.MoreVert, stringResource(R.string.more), onClick = { menu = true })
                CtrlDropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                    CtrlMenuItem(stringResource(R.string.rename), onClick = { menu = false; renaming = true }, leadingIcon = Icons.Outlined.DriveFileRenameOutline)
                    CtrlMenuItem(stringResource(R.string.device_type), onClick = { menu = false; pickingType = true }, leadingIcon = Icons.Outlined.Category)
                    CtrlMenuItem(stringResource(R.string.room), onClick = { menu = false; roomSheet = true }, leadingIcon = Icons.Outlined.MeetingRoom)
                    CtrlMenuItem(stringResource(R.string.layout), onClick = { menu = false; layoutSheet = true }, leadingIcon = Icons.Outlined.Dashboard)
                    CtrlMenuItem(stringResource(R.string.sleep_timer), onClick = { menu = false; sleepSheet = true }, leadingIcon = Icons.Outlined.Bedtime)
                    CtrlMenuItem(
                        stringResource(R.string.export_flipper),
                        onClick = {
                            menu = false
                            exportIr.launch(remote.name.replace(Regex("[^A-Za-z0-9 _-]"), "").trim().replace(' ', '_').ifEmpty { "remote" } + ".ir")
                        },
                        leadingIcon = Icons.Outlined.FileDownload,
                    )
                    CtrlMenuItem(
                        stringResource(R.string.delete_remote),
                        onClick = { menu = false; confirmDelete = true },
                        leadingIcon = Icons.Outlined.Delete,
                        destructive = true,
                    )
                }
            }
        }

        CompositionLocalProvider(LocalKeyHost provides host) {
            Column(
                Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .navigationBarsPadding()
                    .padding(top = 8.dp, bottom = 32.dp),
            ) {
                if (!c.blaster.available) NoBlasterBanner()
                if (editing) {
                    Text(
                        stringResource(R.string.edit_hint),
                        style = MaterialTheme.typography.bodyMedium,
                        color = CtrlColors.Muted,
                        modifier = Modifier.padding(horizontal = Gutter, vertical = 4.dp),
                    )
                    Spacer(Modifier.height(12.dp))
                }
                if (remote.buttons.isEmpty() && !editing) {
                    Box(Modifier.fillMaxWidth().heightIn(min = 420.dp)) {
                        MessageView(
                            Icons.Outlined.Edit,
                            stringResource(R.string.no_buttons),
                            stringResource(R.string.no_buttons_body),
                            actionLabel = stringResource(R.string.add_buttons),
                            onAction = { editing = true },
                        )
                    }
                } else {
                    if (remote.type == DeviceType.AC && !editing) {
                        AcPanel(
                            remote,
                            asked.state,
                            // Not from what the page showed at the tap: several taps can come before it is drawn again.
                            onSend = { next -> next(asked.state ?: c.remotes.get(id)?.acState)?.let { b -> c.blaster.send(b.code, onPress(b)) } },
                            modifier = AcPanelPadding,
                        )
                    }
                    if (remote.layout == LayoutKind.GRID) {
                        GridRemoteLayout(remote = remote, editing = editing, onAddButton = { editTarget = EditTarget(null, null) })
                    } else {
                        RemoteLayout(
                            remote = remote,
                            showNumbers = settings.showNumberPad,
                            editing = editing,
                            onAddButton = { editTarget = EditTarget(null, null) },
                        )
                    }
                }
            }
        }
    }

    editTarget?.let { target ->
        val index = target.button?.let { b -> remote.buttons.indexOfFirst { it.id == b.id } } ?: -1
        fun move(by: Int) {
            val b = target.button ?: return
            c.remotes.update(id) { r ->
                val list = r.buttons.toMutableList()
                val from = list.indexOfFirst { it.id == b.id }
                val to = from + by
                if (from < 0 || to !in list.indices) return@update r
                list.add(to, list.removeAt(from))
                r.copy(buttons = list)
            }
        }
        ButtonEditorSheet(
            button = target.button,
            presetRole = target.role,
            isAc = remote.type == DeviceType.AC,
            onMoveEarlier = if (remote.layout == LayoutKind.GRID && index > 0) ({ move(-1) }) else null,
            onMoveLater = if (remote.layout == LayoutKind.GRID && index >= 0 && index < remote.buttons.size - 1) ({ move(+1) }) else null,
            onDismiss = { editTarget = null },
            onSave = { saved ->
                c.remotes.update(id) { r ->
                    // A button given a spot that's already taken moves the old one to "More buttons".
                    val others = r.buttons.filter { it.id != saved.id }.map {
                        if (saved.role != null && it.role == saved.role) it.copy(role = null) else it
                    }
                    val index = r.buttons.indexOfFirst { it.id == saved.id }
                    val list = others.toMutableList()
                    if (index >= 0) list.add(index.coerceAtMost(list.size), saved) else list.add(saved)
                    r.copy(buttons = list)
                }
                editTarget = null
            },
            onDelete = target.button?.let { b ->
                {
                    c.remotes.update(id) { r -> r.copy(buttons = r.buttons.filter { it.id != b.id }) }
                    editTarget = null
                }
            },
        )
    }

    if (layoutSheet) LayoutSheet(remote, onDismiss = { layoutSheet = false })
    if (sleepSheet) SleepSheet(remote, onDismiss = { sleepSheet = false })
    if (roomSheet) RoomSheet(remote, onDismiss = { roomSheet = false })

    if (renaming) {
        NameDialog(stringResource(R.string.rename_remote), remote.name, onDismiss = { renaming = false }) { name ->
            c.remotes.update(id) { it.copy(name = name) }
            renaming = false
        }
    }

    if (pickingType) {
        ChoiceSheet(stringResource(R.string.device_type), DeviceType.entries.map { it to stringResource(it.label) }, remote.type, onDismiss = { pickingType = false }) { t ->
            c.remotes.update(id) { it.copy(type = t) }
            pickingType = false
        }
    }

    if (confirmDelete) {
        ConfirmDialog(
            stringResource(R.string.delete_remote_title, remote.name),
            stringResource(R.string.delete_remote_body),
            stringResource(R.string.delete),
            onDismiss = { confirmDelete = false },
        ) {
            confirmDelete = false
            c.remotes.delete(id)
        }
    }
}

/** A small light in the top bar that glows each time a signal goes out, like the LED on a real remote. */
@Composable
private fun BeamLight() {
    val blaster = LocalContext.current.container.blaster
    val glow = remember { Animatable(0f) }
    LaunchedEffect(blaster) {
        blaster.beams.collect {
            glow.snapTo(1f)
            launch { glow.animateTo(0f, tween(420)) }
        }
    }
    // A Ctrl status square that flashes in the accent (the readable accent, so it shows on light too).
    val accent = CtrlColors.AccentText
    val idle = CtrlColors.EmptyCell
    Box(
        Modifier
            .padding(horizontal = 6.dp)
            .size(22.dp)
            .drawBehind {
                val g = glow.value
                val r = CornerRadius(3.dp.toPx())
                if (g > 0f) drawRoundRect(accent.copy(alpha = 0.30f * g), cornerRadius = CornerRadius(6.dp.toPx()))
                val d = 8.dp.toPx()
                drawRoundRect(
                    lerpColor(idle, accent, g),
                    topLeft = Offset((size.width - d) / 2, (size.height - d) / 2),
                    size = Size(d, d),
                    cornerRadius = r,
                )
            },
    )
}

private fun lerpColor(a: Color, b: Color, t: Float): Color = androidx.compose.ui.graphics.lerp(a, b, t.coerceIn(0f, 1f))

@Composable
private fun NoBlasterBanner() {
    WarningCard(
        stringResource(R.string.no_blaster_banner),
        Icons.Outlined.WarningAmber,
        Modifier.padding(horizontal = Gutter, vertical = 8.dp),
    )
}
