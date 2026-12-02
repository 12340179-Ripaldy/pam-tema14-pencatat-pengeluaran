package id.ac.itera.pencatatpengeluaran.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.pencatatpengeluaran.data.PenyimpananPengeluaran
import id.ac.itera.pencatatpengeluaran.model.KategoriPengeluaran
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormPengeluaranViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormPengeluaranUiState())
    val uiState: StateFlow<FormPengeluaranUiState> = _uiState.asStateFlow()

    fun ubahJudul(teks: String) {
        _uiState.update { it.copy(judul = teks.take(50), pesan = null) }
    }

    fun ubahNominal(teks: String) {
        val hanyaAngka = teks.filter { it.isDigit() }
        _uiState.update { it.copy(nominalTeks = hanyaAngka, pesan = null) }
    }

    fun pilihKategori(kategori: KategoriPengeluaran) {
        _uiState.update { it.copy(kategori = kategori) }
    }

    fun ubahMetodeBayar(teks: String) {
        _uiState.update { it.copy(metodeBayar = teks, pesan = null) }
    }

    fun ubahCatatan(teks: String) {
        _uiState.update { it.copy(catatan = teks) }
    }

    fun kosongkan() {
        _uiState.value = FormPengeluaranUiState()
    }

    fun simpan(onSelesai: () -> Unit = {}) {
        val current = _uiState.value
        val nominal = current.nominalAngka ?: return
        if (!current.bisaSimpan) return

        viewModelScope.launch {
            _uiState.update { it.copy(sedangMenyimpan = true) }
            delay(300)
            PenyimpananPengeluaran.tambah(
                judul = current.judul,
                nominal = nominal,
                kategori = current.kategori,
                metodeBayar = current.metodeBayar,
                catatan = current.catatan
            )
            _uiState.value = FormPengeluaranUiState(pesan = "Pengeluaran berhasil disimpan")
            onSelesai()
        }
    }
}
