package com.vknxworks.beamctrl.ui.nav
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.windowInsetsPadding
import com.vknxworks.beamctrl.ui.theme.islandSource

import com.vknxworks.beamctrl.ui.theme.pulseBackground
import com.vknxworks.beamctrl.ui.theme.PulseStatusBar
import com.vknxworks.beamctrl.ui.theme.pulseGlow
import com.vknxworks.beamctrl.ui.theme.LocalCtrlColors
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.annotation.StringRes
import com.vknxworks.beamctrl.R
import androidx.compose.ui.res.stringResource
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.SettingsRemote
import androidx.compose.material.icons.outlined.AddCircleOutline
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.SettingsRemote
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.coroutines.launch
import com.vknxworks.beamctrl.container
import com.vknxworks.beamctrl.ui.add.AddScreen
import com.vknxworks.beamctrl.ui.add.BrandScreen
import com.vknxworks.beamctrl.ui.add.FindBrandScreen
import com.vknxworks.beamctrl.ui.library.LibraryBrandScreen
import com.vknxworks.beamctrl.ui.library.LibraryCategoryScreen
import com.vknxworks.beamctrl.ui.library.LibraryDeviceScreen
import com.vknxworks.beamctrl.ui.library.LibraryScreen
import com.vknxworks.beamctrl.ui.poweroff.PowerOffScreen
import com.vknxworks.beamctrl.ui.macros.MacroScreen
import com.vknxworks.beamctrl.ui.components.LocalBottomClearance
import com.vknxworks.beamctrl.ui.components.ConfirmDialog
import com.vknxworks.beamctrl.ui.components.CtrlAlertDialog
import com.vknxworks.beamctrl.data.crypto.StorageProblem
import com.vknxworks.beamctrl.ui.components.CtrlBottomBar
import com.vknxworks.beamctrl.ui.components.MessageView
import com.vknxworks.beamctrl.ui.components.TabItem
import com.vknxworks.beamctrl.ui.theme.CtrlColors
import com.vknxworks.beamctrl.ui.remote.RemoteScreen
import com.vknxworks.beamctrl.ui.remotes.RemotesScreen
import com.vknxworks.beamctrl.ui.settings.SettingsScreen
import com.vknxworks.beamctrl.ui.settings.YouScreen

@Composable
fun AppRoot() {
    val c = LocalContext.current.container
    val ready by c.remotes.ready.collectAsStateWithLifecycle()
    val remotesUnreadable by c.remotes.unreadable.collectAsStateWithLifecycle()
    val extrasReady by c.extras.ready.collectAsStateWithLifecycle()
    val extrasUnreadable by c.extras.unreadable.collectAsStateWithLifecycle()
    val unreadable = remotesUnreadable || extrasUnreadable
    Surface(Modifier.fillMaxSize().pulseBackground(), color = androidx.compose.ui.graphics.Color.Transparent, contentColor = androidx.compose.material3.MaterialTheme.colorScheme.onBackground) {
        if (!ready || !extrasReady) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = CtrlColors.AccentText) }
        } else if (unreadable) {
            UnreadableRemotes()
        } else {
            MainScaffold()
            StorageWarning()
        }
    }
}

/**
 * Shown once per start (and per kind of problem) when the remotes can't be stored encrypted because the phone's key storage gives no key:
 * BeamCtrl then writes nothing unencrypted (changes last until the app closes), or keeps using the ordinary
 * file it already had from before encryption.
 */
@Composable
private fun StorageWarning() {
    val c = LocalContext.current.container
    val a by c.remotes.storageProblem.collectAsStateWithLifecycle()
    val b by c.extras.storageProblem.collectAsStateWithLifecycle()
    val problem = listOfNotNull(a, b).minByOrNull { it.ordinal } ?: return
    // Once per kind of problem: "not saved" is news even after "not encrypted" was read.
    var seen by androidx.compose.runtime.saveable.rememberSaveable(problem) { mutableStateOf(false) }
    if (seen) return
    val notSaved = problem == StorageProblem.NOT_SAVED
    CtrlAlertDialog(
        onDismissRequest = { seen = true },
        title = { Text(stringResource(if (notSaved) R.string.storage_not_saved_title else R.string.storage_not_encrypted_title), style = MaterialTheme.typography.titleLarge) },
        text = { Text(stringResource(if (notSaved) R.string.storage_not_saved_body else R.string.storage_not_encrypted_body), style = MaterialTheme.typography.bodyMedium) },
        confirmButton = { TextButton(onClick = { seen = true }) { Text(stringResource(R.string.storage_warning_ok), color = CtrlColors.Text) } },
    )
}

/**
 * The saved remotes are encrypted and can't be opened (the key in the phone's secure storage is gone or
 * changed). Nothing was deleted or changed: say so, offer to try again, and only start empty when asked to,
 * keeping the unreadable files aside.
 */
@Composable
private fun UnreadableRemotes() {
    val c = LocalContext.current.container
    val remotes = c.remotes
    val scope = rememberCoroutineScope()
    var confirm by remember { mutableStateOf(false) }
    Box(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
        MessageView(
            icon = Icons.Outlined.Lock,
            title = stringResource(R.string.unreadable_title),
            body = stringResource(R.string.unreadable_body),
            actionLabel = stringResource(R.string.unreadable_retry),
            onAction = { remotes.retry(); c.extras.retry() },
        )
        TextButton(onClick = { confirm = true }, modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 16.dp)) {
            Text(stringResource(R.string.unreadable_start_empty), color = CtrlColors.Muted)
        }
    }
    if (confirm) {
        ConfirmDialog(
            title = stringResource(R.string.unreadable_start_empty_title),
            body = stringResource(R.string.unreadable_start_empty_body),
            confirm = stringResource(R.string.unreadable_start_empty),
            onDismiss = { confirm = false },
        ) {
            confirm = false
            scope.launch {
                remotes.startEmpty(keep = true)
                c.extras.startEmpty(keep = true)
            }
        }
    }
}

private data class TopDest(val route: Any, @StringRes val label: Int, val icon: ImageVector, val selectedIcon: ImageVector)

/** The tab's icon and its name in the phone's language. */
@Composable
private fun TopDest.item(): TabItem = TabItem(stringResource(label), icon, selectedIcon)

/** Only content tabs: Settings, Backup and About open from the profile picture. */
private val topDestinations = listOf(
    TopDest(RemotesRoute, R.string.tab_remotes, Icons.Outlined.SettingsRemote, Icons.Filled.SettingsRemote),
    TopDest(AddRoute, R.string.tab_add, Icons.Outlined.AddCircleOutline, Icons.Filled.AddCircle),
)

@Composable
private fun MainScaffold() {
    val navController = rememberNavController()
    val navigator = remember(navController) { Navigator(navController) }
    val backStack by navController.currentBackStackEntryAsState()
    val dest = backStack?.destination
    val selectedIndex = topDestinations.indexOfFirst { top -> dest?.hierarchy?.any { it.hasRoute(top.route::class) } == true }

    fun selectTab(i: Int) {
        // The tab you're already on: back to the top of its page.
        if (i == selectedIndex) { TabReselect.fire(topDestinations[i].route); return }
        navController.navigate(topDestinations[i].route) {
            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    CompositionLocalProvider(LocalNavigator provides navigator) {
        // One navigation host for both layouts: turning the phone keeps the page you were on.
        val host = remember(navController) { androidx.compose.runtime.movableContentOf { AppNavHost(navController) } }
        BoxWithConstraints(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).pulseGlow(LocalCtrlColors.current.isDark).windowInsetsPadding(sideInsets())) {
            if (maxWidth >= 600.dp) {
                // Tablets and unfolded foldables: a side rail.
                Row(Modifier.fillMaxSize()) {
                    NavigationRail(
                        containerColor = androidx.compose.ui.graphics.Color.Transparent, contentColor = androidx.compose.material3.MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.fillMaxHeight().statusBarsPadding(),
                    ) {
                        Spacer(Modifier.weight(1f))
                        topDestinations.forEachIndexed { i, dest ->
                            val top = dest.item()
                            val selected = i == selectedIndex
                            NavigationRailItem(
                                selected = selected,
                                onClick = { selectTab(i) },
                                icon = { Icon(if (selected) top.selectedIcon else top.icon, contentDescription = top.label) },
                                label = { Text(top.label, Modifier.padding(horizontal = 8.dp), maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = CtrlColors.OnAccent,
                                    selectedTextColor = CtrlColors.Text,
                                    indicatorColor = CtrlColors.Accent,
                                    unselectedIconColor = CtrlColors.Muted,
                                    unselectedTextColor = CtrlColors.Muted,
                                ),
                            )
                        }
                        Spacer(Modifier.weight(1f))
                    }
                    Box(Modifier.weight(1f).fillMaxHeight().navigationBarsPadding()) { host() }
                }
            } else {
                PhoneLayout(
                    host = host,
                    showTabs = selectedIndex >= 0,
                    selectedIndex = selectedIndex,
                    onSelect = ::selectTab,
                )
            }
            PulseStatusBar(LocalCtrlColors.current.isDark)
        }
    }
}

/**
 * Phones: content runs edge to edge and scrolls under the floating bottom bar (20dp from the sides, 12dp
 * above the navigation bar). The bar shows on the main tabs; remotes and other pushed screens get the
 * full height.
 */
@Composable
private fun PhoneLayout(
    host: @Composable () -> Unit,
    showTabs: Boolean,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
) {
    val density = LocalDensity.current
    var overlayHeight by remember { mutableStateOf(0.dp) }

    CompositionLocalProvider(LocalBottomClearance provides if (showTabs) overlayHeight else 0.dp) {
        Box(Modifier.fillMaxSize()) {
            host()
            AnimatedVisibility(
                visible = showTabs,
                enter = fadeIn() + slideInVertically { it / 2 },
                exit = fadeOut() + slideOutVertically { it / 2 },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .onSizeChanged { overlayHeight = with(density) { it.height.toDp() } },
            ) {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(start = 20.dp, end = 20.dp, bottom = 12.dp),
                ) {
                    CtrlBottomBar(
                        items = topDestinations.map { it.item() },
                        selectedIndex = selectedIndex,
                        onSelect = onSelect,
                    )
                }
            }
        }
    }
}

@Composable
private fun AppNavHost(navController: NavHostController) {
    NavHost(navController, startDestination = RemotesRoute, modifier = Modifier.islandSource()) {
        composable<RemotesRoute> { RemotesScreen() }
        composable<AddRoute> { AddScreen() }
        composable<YouRoute> { YouScreen() }
        composable<SettingsRoute> { SettingsScreen() }

        composable<RemoteRoute> {
            val r = it.toRoute<RemoteRoute>()
            RemoteScreen(r.id, r.edit)
        }
        composable<BrandRoute> { BrandScreen(it.toRoute<BrandRoute>().id) }
        composable<FindBrandRoute> { FindBrandScreen() }

        composable<LibraryRoute> { LibraryScreen(it.toRoute<LibraryRoute>().query) }
        composable<LibraryCategoryRoute> { LibraryCategoryScreen(it.toRoute<LibraryCategoryRoute>().category) }
        composable<LibraryBrandRoute> {
            val r = it.toRoute<LibraryBrandRoute>()
            LibraryBrandScreen(r.category, r.brand)
        }
        composable<LibraryDeviceRoute> { LibraryDeviceScreen(it.toRoute<LibraryDeviceRoute>().id) }
        composable<PowerOffRoute> { PowerOffScreen() }
        composable<MacroRoute> { MacroScreen(it.toRoute<MacroRoute>().id) }
    }
}

/**
 * Sideways, the navigation buttons and the camera cutout sit at the left or right edge: the screens keep clear of
 * them (the background still runs edge to edge).
 */
@Composable
private fun sideInsets(): androidx.compose.foundation.layout.WindowInsets =
    androidx.compose.foundation.layout.WindowInsets.navigationBars.union(androidx.compose.foundation.layout.WindowInsets.displayCutout)
        .only(androidx.compose.foundation.layout.WindowInsetsSides.Horizontal)
