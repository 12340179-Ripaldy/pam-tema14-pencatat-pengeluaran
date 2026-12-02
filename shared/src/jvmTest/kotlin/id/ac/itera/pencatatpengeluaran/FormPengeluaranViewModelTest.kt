package id.ac.itera.pencatatpengeluaran

import id.ac.itera.pencatatpengeluaran.data.PenyimpananPengeluaran
import id.ac.itera.pencatatpengeluaran.data.daftarKategoriPengeluaran
import id.ac.itera.pencatatpengeluaran.ui.FormPengeluaranViewModel
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FormPengeluaranViewModelTest {

    @BeforeTest
    fun setUp() {
        PenyimpananPengeluaran.reset()
    }

    @AfterTest
    fun tearDown() {
        PenyimpananPengeluaran.reset()
    }

    @Test
    fun testValidasiFormDanTambahKePenyimpanan() {
        val vm = FormPengeluaranViewModel()
        assertFalse(vm.uiState.value.bisaSimpan)

        vm.ubahJudul("Es")
        vm.ubahNominal("15000")
        assertFalse(vm.uiState.value.bisaSimpan)
        assertEquals("Judul minimal 3 karakter", vm.uiState.value.errorJudul)

        vm.ubahJudul("Nasi Padang Kantin GKU")
        vm.ubahNominal("22000")
        vm.pilihKategori(daftarKategoriPengeluaran.first())
        vm.ubahMetodeBayar("QRIS")
        vm.ubahCatatan("Rendang + es jeruk")
        assertTrue(vm.uiState.value.bisaSimpan)

        val jumlahAwal = PenyimpananPengeluaran.daftar.value.size
        PenyimpananPengeluaran.tambah(
            judul = vm.uiState.value.judul,
            nominal = vm.uiState.value.nominalAngka!!,
            kategori = vm.uiState.value.kategori,
            metodeBayar = vm.uiState.value.metodeBayar,
            catatan = vm.uiState.value.catatan
        )
        assertEquals(jumlahAwal + 1, PenyimpananPengeluaran.daftar.value.size)
        assertEquals("Nasi Padang Kantin GKU", PenyimpananPengeluaran.daftar.value.first().judul)
    }
}
