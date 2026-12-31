package com.vknxworks.beamctrl.data

import com.vknxworks.beamctrl.ir.IrCode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** The next step on an air conditioner's page, while codes are still on their way. */
class AcAskedTest {
    private val remote = Remote(
        name = "Attic", type = DeviceType.AC,
        buttons = (20..25).map { button("Cool $it", AcState(AcMode.COOL, it, AcFan.LOW)) } +
            button("Cool 21 high", AcState(AcMode.COOL, 21, AcFan.HIGH)) + button("Heat 21 high", AcState(AcMode.HEAT, 21, AcFan.HIGH)) +
            button("Heat 21 low", AcState(AcMode.HEAT, 21, AcFan.LOW)),
    )
    private val asked = AcAsked()
    private var sent: AcState? = AcState(AcMode.COOL, 21, AcFan.LOW)
    private val line = mutableListOf<Pair<Int, AcState>>()

    private fun button(name: String, state: AcState) = RemoteButton(label = name, code = CODE, ac = state)

    /** A tap: from what was asked for last, or else from what was sent last. */
    private fun tap(next: (AcState?) -> RemoteButton?): Int? = next(asked.state ?: sent)?.let(::acStateOf)?.let { s ->
        line += asked.ask(s) to s
        s.temperature
    }

    private fun answer(ok: Boolean) {
        val (turn, state) = line.removeAt(0)
        if (ok) sent = state
        asked.done(turn)
    }

    private fun warmer() = tap { AcControl.step(remote, it, +1) }

    @Test fun `three quick taps are three degrees`() {
        assertEquals(listOf(22, 23, 24), listOf(warmer(), warmer(), warmer()))
        repeat(3) { answer(true) }
        assertNull(asked.state)
        assertEquals(24, sent?.temperature)
    }

    @Test fun `one refused in between doesn't move the others`() {
        repeat(3) { warmer() }
        answer(true)
        answer(false)
        assertEquals(22, sent?.temperature)
        assertEquals(24, asked.state?.temperature)
        answer(true)
        assertEquals(24, sent?.temperature)
    }

    @Test fun `the last one refused - on from what was sent`() {
        repeat(2) { warmer() }
        answer(true)
        answer(false)
        assertNull(asked.state)
        assertEquals(23, warmer())
    }

    @Test fun `a mode right after a fan keeps the fan`() {
        tap { AcControl.forFan(remote, it, AcFan.HIGH) }
        tap { AcControl.forMode(remote, it, AcMode.HEAT) }
        assertEquals(AcState(AcMode.HEAT, 21, AcFan.HIGH), asked.state)
    }

    private companion object {
        val CODE: IrCode = IrCode.Nec(4, 8)
    }
}
