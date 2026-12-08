package com.vstoianov.amazcgm

import com.vstoianov.amazcgm.ble.ScanFrames
import com.vstoianov.amazcgm.cgm.CgmType
import com.vstoianov.amazcgm.cgm.CodeEntry
import com.vstoianov.amazcgm.cgm.DexcomMode
import org.json.JSONObject
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class CodeEntryJsonTest {

    @Test
    fun `dexcom G7 ONE+ entry json`() {
        val json = CodeEntry(CgmType.DEXCOM_ONE_PLUS, "1234").toJson()
        assertEquals(setOf("schema", "sensorType", "code", "mode"), json.keys().asSequence().toSet())
        assertEquals("coexist", json.getString("mode"))
        assertEquals("2", json.getString("schema"))
        assertEquals("769", json.getString("sensorType"))
        assertEquals("1234", json.getString("code"))
        assertFalse(json.has("serial"))
    }

    @Test
    fun `dexcom primary mode is written`() {
        val json = CodeEntry(CgmType.DEXCOM_ONE_PLUS, "1234", mode = DexcomMode.PRIMARY).toJson()
        assertEquals("primary", json.getString("mode"))
    }

    @Test
    fun `mode is not written for sibionics`() {
        val json = CodeEntry(CgmType.SIBIONICS_SG1, "AB12CD", mode = DexcomMode.PRIMARY).toJson()
        assertFalse(json.has("mode"))
    }

    @Test
    fun `mode parsing defaults to coexist`() {
        assertEquals(DexcomMode.PRIMARY, DexcomMode.of("PRIMARY"))
        assertEquals(DexcomMode.COEXIST, DexcomMode.of(null))
        assertEquals(DexcomMode.COEXIST, DexcomMode.of("other"))
    }

    @Test
    fun `serial is included when given`() {
        val json = CodeEntry(CgmType.SIBIONICS_SG1, "AB12CD", "LT12345").toJson()
        assertEquals("513", json.getString("sensorType"))
        assertEquals("LT12345", json.getString("serial"))
    }

    @Test(expected = IllegalArgumentException::class)
    fun `NFC types are rejected`() {
        CodeEntry(CgmType.LIBRE2_EU, "1234")
    }

    @Test
    fun `code entry survives BLE framing`() {
        val bytes = CodeEntry(CgmType.DEXCOM_ONE_PLUS, "0042", "SN1").toJson().toString().toByteArray()
        val back = ScanFrames.reassemble(ScanFrames.frames(bytes).reversed())
        assertArrayEquals(bytes, back)
        assertEquals("769", JSONObject(String(back!!)).getString("sensorType"))
    }
}
