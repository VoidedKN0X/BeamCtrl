package com.vknxworks.beamctrl.ui.add

import android.net.Uri
import com.vknxworks.beamctrl.R
import androidx.compose.material.icons.outlined.PlaylistPlay
import com.vknxworks.beamctrl.ui.macros.NewMacroDialog
import com.vknxworks.beamctrl.ui.nav.MacroRoute
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import android.provider.OpenableColumns
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.LibraryBooks
import androidx.compose.material.icons.outlined.PowerSettingsNew
import androidx.compose.material.icons.outlined.FileUpload
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Tv
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.unit.dp
import com.vknxworks.beamctrl.container
import com.vknxworks.beamctrl.data.DeviceType
import com.vknxworks.beamctrl.data.FileTooBigException
import com.vknxworks.beamctrl.data.Remote
import com.vknxworks.beamctrl.data.readTextCapped
import com.vknxworks.beamctrl.ir.CodeLibrary
import com.vknxworks.beamctrl.ir.ImportFile
import com.vknxworks.beamctrl.ir.protocolLabel
import com.vknxworks.beamctrl.ui.components.Group
import com.vknxworks.beamctrl.ui.components.GroupRow
import com.vknxworks.beamctrl.ui.components.LocalBottomClearance
import com.vknxworks.beamctrl.ui.components.NameDialog
import com.vknxworks.beamctrl.ui.components.TabTitle
import com.vknxworks.beamctrl.ui.nav.BrandRoute
import com.vknxworks.beamctrl.ui.nav.FindBrandRoute
import com.vknxworks.beamctrl.ui.nav.LibraryRoute
import com.vknxworks.beamctrl.ui.nav.PowerOffRoute
import com.vknxworks.beamctrl.ui.library.rememberLibrarySize
import com.vknxworks.beamctrl.ui.nav.LocalNavigator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** The Add tab: ready-made TV remotes, a brand finder, Flipper imports and blank remotes. */
@Composable
fun AddScreen() {
    val context = LocalContext.current
    val texts = LocalResources.current
    val c = context.container
    val nav = LocalNavigator.current
    val scope = rememberCoroutineScope()
    var naming by remember { mutableStateOf(false) }
    var newMacro by remember { mutableStateOf(false) }

    val importIr = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    val text = context.contentResolver.openInputStream(uri)?.use { it.readTextCapped() }.orEmpty()
                    val name = displayName(context, uri)?.substringBeforeLast('.')?.replace('_', ' ')?.trim()
                    name to ImportFile.read(text, texts.getString(R.string.button_default))
                }
            }
            result.onSuccess { (name, parsed) ->
                if (parsed.buttons.isEmpty()) {
                    Toast.makeText(context, texts.getString(R.string.import_no_signals), Toast.LENGTH_LONG).show()
                    return@onSuccess
                }
                val remote = c.remotes.add(
                    Remote(
                        name = parsed.name?.ifBlank { null } ?: name?.ifBlank { null } ?: texts.getString(R.string.import_default_name),
                        type = DeviceType.OTHER,
                        brand = parsed.brand?.ifBlank { null },
                        buttons = parsed.buttons,
                    ),
                )
                val skipped = parsed.skipped.size
                val imported = texts.getQuantityString(R.plurals.import_done, parsed.buttons.size, parsed.buttons.size)
                Toast.makeText(
                    context,
                    if (skipped > 0) texts.getQuantityString(R.plurals.import_done_skipped, skipped, imported, skipped) else imported,
                    Toast.LENGTH_LONG,
                ).show()
                nav.openRemote(remote.id, fromAdd = true)
            }.onFailure {
                val message = if (it is FileTooBigException) R.string.import_too_big else R.string.import_unreadable
                Toast.makeText(context, texts.getString(message), Toast.LENGTH_SHORT).show()
            }
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState().also { com.vknxworks.beamctrl.ui.nav.ScrollToTopOnReselect(com.vknxworks.beamctrl.ui.nav.AddRoute, it) })
            .statusBarsPadding()
            .padding(bottom = 24.dp + LocalBottomClearance.current),
    ) {
        TabTitle(stringResource(R.string.add_title))

        val librarySize = rememberLibrarySize()
        Group(
            stringResource(R.string.library_title),
            footer = stringResource(R.string.add_library_footer),
        ) {
            GroupRow(
                stringResource(R.string.add_library_search),
                librarySize?.let {
                    pluralStringResource(R.plurals.add_library_size, it, java.text.NumberFormat.getIntegerInstance().format(it))
                } ?: stringResource(R.string.loading),
                icon = Icons.Outlined.LibraryBooks,
                showChevron = true,
                onClick = { nav.navigate(LibraryRoute()) },
            )
        }

        Group(footer = stringResource(R.string.add_find_footer)) {
            GroupRow(
                stringResource(R.string.find_title),
                stringResource(R.string.add_find_subtitle),
                icon = Icons.Outlined.Search,
                showChevron = true,
                onClick = { nav.navigate(FindBrandRoute) },
            )
            GroupRow(
                stringResource(R.string.poweroff_title),
                stringResource(R.string.add_poweroff_subtitle),
                icon = Icons.Outlined.PowerSettingsNew,
                showChevron = true,
                onClick = { nav.navigate(PowerOffRoute) },
            )
        }

        Group(stringResource(R.string.add_brands)) {
            CodeLibrary.brands.forEach { brand ->
                GroupRow(
                    brand.title(context),
                    pluralStringResource(R.plurals.buttons_count, brand.keys.size, brand.keys.size),
                    icon = Icons.Outlined.Tv,
                    value = brand.keys.first().second.protocolLabel(context).uppercase(),
                    showChevron = true,
                    onClick = { nav.navigate(BrandRoute(brand.id)) },
                )
            }
        }

        Group(
            stringResource(R.string.add_build),
            footer = stringResource(R.string.add_build_footer),
        ) {
            GroupRow(
                stringResource(R.string.add_import),
                stringResource(R.string.add_import_subtitle),
                icon = Icons.Outlined.FileUpload,
                showChevron = true,
                onClick = { importIr.launch(arrayOf("*/*")) },
            )
            GroupRow(
                stringResource(R.string.macro_new),
                stringResource(R.string.add_macro_subtitle),
                icon = Icons.Outlined.PlaylistPlay,
                showChevron = true,
                onClick = { newMacro = true },
            )
            GroupRow(
                stringResource(R.string.add_blank),
                stringResource(R.string.add_blank_subtitle),
                icon = Icons.Outlined.Edit,
                showChevron = true,
                onClick = { naming = true },
            )
        }
    }

    if (newMacro) {
        NewMacroDialog(onDismiss = { newMacro = false }) { id ->
            newMacro = false
            nav.navigate(MacroRoute(id))
        }
    }

    if (naming) {
        NameDialog(stringResource(R.string.new_remote), stringResource(R.string.new_remote_default), confirm = stringResource(R.string.create), onDismiss = { naming = false }) { name ->
            naming = false
            val remote = c.remotes.add(Remote(name = name, type = DeviceType.OTHER))
            nav.openRemote(remote.id, edit = true, fromAdd = true)
        }
    }
}

private fun displayName(context: android.content.Context, uri: Uri): String? = runCatching {
    context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
        if (cursor.moveToFirst()) cursor.getString(0) else null
    }
}.getOrNull()
