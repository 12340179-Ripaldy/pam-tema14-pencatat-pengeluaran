package id.ac.itera.pencatatpengeluaran

import id.ac.itera.pencatatpengeluaran.data.SumberPengeluaranPalsu
import id.ac.itera.pencatatpengeluaran.model.StatusPengeluaran
import id.ac.itera.pencatatpengeluaran.model.adaStruk
import id.ac.itera.pencatatpengeluaran.model.ringkas
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs

class SumberPengeluaranTest {

    @Test
    fun testAmbilDanPantauPerubahanStatus() = runBlocking {
        val sumber = SumberPengeluaranPalsu()

        val dataAwal = sumber.ambil(1)
        assertEquals(1, dataAwal.id)
        assertFalse(dataAwal.adaStruk())
        println("Ambil: ${dataAwal.ringkas()}")

        val daftarStatus = sumber.pantau(1).toList()
        assertEquals(3, daftarStatus.size)
        assertIs<StatusPengeluaran.Draf>(daftarStatus[0].status)
        assertIs<StatusPengeluaran.Tercatat>(daftarStatus[1].status)
        assertIs<StatusPengeluaran.Dibatalkan>(daftarStatus[2].status)

        daftarStatus.forEach { println("Pantau: ${it.ringkas()}") }
    }
}
