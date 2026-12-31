package com.vknxworks.beamctrl.ir

import android.content.Context
import com.vknxworks.beamctrl.R
import android.hardware.ConsumerIrManager
import android.os.SystemClock
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.asCoroutineDispatcher
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger

/** A button currently held down. Call [release] when the finger lifts. */
fun interface Press {
    fun release()
}

/**
 * The phone's IR blaster. Every transmission goes through one background thread, so presses
 * are sent in order and never overlap.
 */
class Blaster(context: Context) {
    private val appContext: Context = context.applicationContext
    private val ir: ConsumerIrManager? = context.getSystemService(ConsumerIrManager::class.java)
    private val dispatcher = Executors.newSingleThreadExecutor { r -> Thread(r, "beamctrl-ir") }.asCoroutineDispatcher()
    private val scope = CoroutineScope(SupervisorJob() + dispatcher)
    private var toggle = false

    /** Goes up in [releaseAll]; a held button stops repeating as soon as it changes. */
    private val holdGeneration = AtomicInteger(0)

    /**
     * Whether this phone has an IR emitter that apps can use. Asked once, the first time it's needed
     * (a call into the system's IR service), rather than while the app is still starting.
     */
    val available: Boolean by lazy { runCatching { ir?.hasIrEmitter() == true }.getOrDefault(false) }

    /**
     * Carrier frequencies the emitter supports, in Hz. Empty when the phone doesn't say. Asked once,
     * the first time it's needed (Settings shows it).
     */
    val carrierRanges: List<IntRange> by lazy {
        if (!available) emptyList() else runCatching {
            ir?.carrierFrequencies?.map { it.minFrequency..it.maxFrequency }.orEmpty()
        }.getOrDefault(emptyList())
    }

    private val _beams = MutableSharedFlow<Unit>(extraBufferCapacity = 16)

    /** Fires every time a signal leaves the emitter (drives the beam light in the UI). */
    val beams: SharedFlow<Unit> = _beams

    private val _errors = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val errors: SharedFlow<String> = _errors

    /** Sends [code] once; [onDone] as in [press]. */
    fun send(code: IrCode, onDone: (sent: Boolean) -> Unit = {}) {
        press(code, repeat = false, onDone).release()
    }

    /**
     * Sends [code] once and returns when it has finished going out, for sending a series of codes
     * one after another (universal power-off). Runs on the same thread as button presses, so it
     * never overlaps them. Returns false if nothing could be sent; codes that can't be encoded
     * are skipped quietly instead of showing an error for each one.
     */
    suspend fun sendAndWait(code: IrCode): Boolean = withContext(dispatcher) {
        if (!available) return@withContext false
        val signal = runCatching { code.encode() }.getOrNull() ?: return@withContext false
        transmit(signal.frequency, signal.once)
    }

    /**
     * Starts sending [code]. With [repeat], holding the button for more than a moment keeps it
     * going (the repeat frames NEC remotes send, or the full code again for other protocols)
     * until [Press.release], for up to [MAX_HOLD_MS]. [onDone] is called once, on the sending thread: true when the code
     * has left the emitter, false without an emitter, for a code that can't be made, or when the phone refused to send it.
     */
    fun press(code: IrCode, repeat: Boolean, onDone: (sent: Boolean) -> Unit = {}): Press {
        val released = AtomicBoolean(false)
        val pressedAt = SystemClock.uptimeMillis()
        val generation = holdGeneration.get()
        fun held() = !released.get() && holdGeneration.get() == generation
        scope.launch {
            if (!available) {
                _errors.tryEmit(appContext.getString(R.string.blaster_none))
                onDone(false)
                return@launch
            }
            val signal = try {
                if (code.usesToggle) toggle = !toggle
                code.encode(toggle)
            } catch (e: Exception) {
                _errors.tryEmit(appContext.getString(R.string.blaster_cant_send, irErrorText(appContext, e)))
                onDone(false)
                return@launch
            }
            if (!transmit(signal.frequency, signal.once) { onDone(true) }) {
                onDone(false)
                return@launch
            }
            if (!repeat) return@launch
            // A quick tap is one press; only start repeating once the button has been held.
            while (held() && SystemClock.uptimeMillis() - pressedAt < HOLD_DELAY_MS) delay(15)
            while (held() && isActive && SystemClock.uptimeMillis() - pressedAt < MAX_HOLD_MS) {
                if (!transmit(signal.frequency, signal.repeat)) break
            }
        }
        return Press { released.set(true) }
    }

    /**
     * Lets go of every held button. Called when BeamCtrl leaves the screen, so a button that was held while
     * the app was closed or the screen turned off never keeps sending where you can't see it.
     */
    fun releaseAll() {
        holdGeneration.incrementAndGet()
    }

    private suspend fun transmit(frequency: Int, pattern: IntArray, onSent: () -> Unit = {}): Boolean {
        val manager = ir ?: return false
        val start = SystemClock.uptimeMillis()
        try {
            manager.transmit(fitFrequency(frequency), pattern)
        } catch (e: Exception) {
            _errors.tryEmit(appContext.getString(R.string.blaster_refused))
            return false
        }
        _beams.tryEmit(Unit)
        onSent()
        // Some phones return from transmit() straight away, others block until it's sent.
        // Either way, wait out the signal (plus a gap if it ends with the LED on) before the next one.
        val durationMs = pattern.fold(0L) { acc, v -> acc + v } / 1000L + if (pattern.size % 2 == 1) 40 else 0
        val remaining = durationMs - (SystemClock.uptimeMillis() - start)
        if (remaining > 0) delay(remaining)
        return true
    }

    /** Uses the requested carrier if the emitter supports it, otherwise the closest one it does. */
    private fun fitFrequency(frequency: Int): Int {
        if (carrierRanges.isEmpty() || carrierRanges.any { frequency in it }) return frequency
        return carrierRanges
            .flatMap { listOf(it.first, it.last) }
            .minByOrNull { kotlin.math.abs(it - frequency) } ?: frequency
    }

    companion object {
        private const val HOLD_DELAY_MS = 450L
        private const val MAX_HOLD_MS = 15_000L
    }
}
