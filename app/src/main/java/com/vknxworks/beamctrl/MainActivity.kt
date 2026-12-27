package com.vknxworks.beamctrl

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.KeyEvent
import android.view.WindowManager
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.vknxworks.beamctrl.ui.lock.AppLockGate
import com.vknxworks.beamctrl.ui.lock.lockCovering
import com.vknxworks.beamctrl.ui.components.shield
import com.vknxworks.beamctrl.ui.nav.AppRoot
import com.vknxworks.beamctrl.ui.remote.VolumeKeys
import com.vknxworks.beamctrl.ui.theme.BeamCtrlTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val c = container
        setContent {
            // Follows the phone's dark theme setting. Status and navigation bars take the background colour,
            // with light icons in dark and dark icons in light.
            val dark = isSystemInDarkTheme()
            DisposableEffect(dark) {
                val bars = if (dark) SystemBarStyle.dark(android.graphics.Color.TRANSPARENT) else SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT)
                enableEdgeToEdge(statusBarStyle = bars, navigationBarStyle = bars)
                onDispose { }
            }
            val settings by c.settings.settings.collectAsStateWithLifecycle()
            // Problems sending a code show up wherever you are.
            LaunchedEffect(Unit) {
                c.blaster.errors.collect { Toast.makeText(this@MainActivity, it, Toast.LENGTH_SHORT).show() }
            }
            // "Hide in screenshots": FLAG_SECURE (also blanks the Recents preview). Always on, whatever the
            // switch says, while the lock screen or a PIN screen shows.
            val secure = settings.hideScreenshots || lockCovering(c.vault)
            // "Hide in recent apps": a blank Recents card; screenshots still work. Always with the app lock on,
            // so Recents never shows what's behind the lock.
            val blankRecents = settings.hideRecents || c.vault.enabled
            LaunchedEffect(secure, blankRecents) {
                if (secure) window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
                else window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
                setRecentsScreenshotEnabled(!blankRecents)
            }
            // The lock screen and PIN screens (only those): no other app's floating window over them, and their content
            // hidden from apps misusing accessibility. Lifted again when they close, so overlays keep working in the rest of the app.
            val shielded = lockCovering(c.vault)
            LaunchedEffect(shielded) { window.shield(shielded, sensitiveData = shielded) }
            BeamCtrlTheme(dark) {
                // Nothing of the app is shown while the app lock is locked.
                AppLockGate { AppRoot() }
            }
        }
    }

    /** Volume keys press Volume up/down on the open remote, when it has them and the setting is on. */
    @SuppressLint("RestrictedApi") // Android's own method; only androidx's version in between is marked as internal
    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        if (VolumeKeys.isVolumeKey(event.keyCode)) {
            val handler = VolumeKeys.handler
            if (handler != null && handler(event)) return true
        }
        return super.dispatchKeyEvent(event)
    }
}

/** The Ctrl / Signal backgrounds behind the status and navigation bars: dark #08080A, light #F5F5F1. */
private val DARK_BAR = android.graphics.Color.rgb(8, 8, 10)
private val LIGHT_BAR = android.graphics.Color.rgb(245, 245, 241)
