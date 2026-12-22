package com.vknxworks.beamctrl.data

import com.vknxworks.beamctrl.data.crypto.DataKeyStore
import com.vknxworks.beamctrl.data.crypto.KeyWrapper
import com.vknxworks.beamctrl.data.crypto.SealedFile
import com.vknxworks.beamctrl.data.crypto.StorageProblem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.io.File
import java.nio.file.Files

/** Without a data key nothing is newly written unencrypted; an older ordinary file keeps working. */
class NoPlainFallbackTest {
    private lateinit var dir: File
    private lateinit var scope: CoroutineScope

    private object Broken : KeyWrapper {
        override fun wrap(plain: ByteArray): ByteArray = throw IllegalStateException("no keystore")
        override fun unwrap(wrapped: ByteArray): ByteArray = throw IllegalStateException("no keystore")
    }

    /** Stands in for the Keystore: reversible, and not the plain bytes. */
    private object Working : KeyWrapper {
        override fun wrap(plain: ByteArray): ByteArray = plain.map { (it.toInt() xor 0x5A).toByte() }.toByteArray()
        override fun unwrap(wrapped: ByteArray): ByteArray = wrap(wrapped)
    }

    @Before fun setUp() {
        dir = Files.createTempDirectory("beam-s3").toFile()
        scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    }

    @After fun tearDown() {
        scope.cancel()
        dir.deleteRecursively()
    }

    private fun repo(wrapper: KeyWrapper) = ExtrasRepository(dir, scope, DataKeyStore(dir, wrapper)).also { r ->
        runBlocking { withTimeout(5_000) { r.ready.first { it } } }
    }

    private fun <T> await(flow: kotlinx.coroutines.flow.Flow<T>, want: (T) -> Boolean): T = runBlocking { withTimeout(5_000) { flow.first(want) } }

    private val file get() = File(dir, "extras.json")

    @Test fun noKeyAndNoFile_keepsInMemoryAndWritesNothing() {
        val r = repo(Broken)
        r.addMacro(Macro(name = "Watch TV"))
        assertEquals(StorageProblem.NOT_SAVED, await(r.storageProblem) { it != null })
        assertEquals(1, r.extras.value.macros.size)
        assertFalse("nothing may be written without a key", file.exists())
        assertFalse(File(dir, "extras.json.tmp").exists())
    }

    @Test fun noKeyButOlderOrdinaryFile_keepsUsingIt() {
        file.writeText("""{"macros":[{"id":"m1","name":"Old","steps":[],"created":1}]}""")
        val r = repo(Broken)
        assertEquals("Old", r.extras.value.macros.single().name)
        assertEquals(StorageProblem.NOT_ENCRYPTED, r.storageProblem.value)
        r.addMacro(Macro(id = "m2", name = "New"))
        await(r.extras) { it.macros.size == 2 }
        // The change reaches the ordinary file, as it did before this version.
        runBlocking { withTimeout(5_000) { while (!file.readText().contains("\"New\"")) kotlinx.coroutines.delay(20) } }
        assertFalse(SealedFile.isSealed(file))
        assertEquals(StorageProblem.NOT_ENCRYPTED, r.storageProblem.value)
    }

    @Test fun withKey_sealsNewAndOlderFiles() {
        file.writeText("""{"macros":[{"id":"m1","name":"Old","steps":[],"created":1}]}""")
        val r = repo(Working)
        assertEquals("Old", r.extras.value.macros.single().name)
        assertTrue("the older file is sealed in place", SealedFile.isSealed(file))
        assertNull(r.storageProblem.value)
        r.addMacro(Macro(id = "m2", name = "New"))
        await(r.extras) { it.macros.size == 2 }
        Thread.sleep(200)
        assertTrue(SealedFile.isSealed(file))
        assertFalse(file.readBytes().toString(Charsets.ISO_8859_1).contains("New"))
        // And it reads back after a restart.
        val again = repo(Working)
        assertEquals(listOf("Old", "New"), again.extras.value.macros.map { it.name })
    }

    @Test fun bytesToStore_neverPlainOverASealedFile() {
        val key = ByteArray(32) { it.toByte() }
        file.writeBytes(SealedFile.seal(key, "x".toByteArray()))
        assertNull(SealedFile.bytesToStore(file, null, "plain".toByteArray()))
        val sealed = SealedFile.seal(key, "y".toByteArray())
        assertTrue(SealedFile.bytesToStore(file, sealed, "plain".toByteArray()) === sealed)
    }
}
