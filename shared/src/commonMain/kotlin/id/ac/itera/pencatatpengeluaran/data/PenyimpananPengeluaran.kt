package id.ac.itera.pencatatpengeluaran.data

import id.ac.itera.pencatatpengeluaran.model.KategoriPengeluaran
import id.ac.itera.pencatatpengeluaran.model.Pengeluaran
import id.ac.itera.pencatatpengeluaran.model.StatusPengeluaran
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

val daftarKategoriPengeluaran: List<KategoriPengeluaran> = listOf(
    KategoriPengeluaran(1, "Makan & Minum", 900_000L),
    KategoriPengeluaran(2, "Transportasi", 300_000L),
    KategoriPengeluaran(3, "Akademik", 250_000L),
    KategoriPengeluaran(4, "Kebutuhan Kos", 500_000L),
    KategoriPengeluaran(5, "Lainnya", 200_000L)
)

object PenyimpananPengeluaran {
    private val _daftar = MutableStateFlow(daftarPengeluaranContoh)
    val daftar: StateFlow<List<Pengeluaran>> = _daftar.asStateFlow()

    fun tambah(
        judul: String,
        nominal: Long,
        kategori: KategoriPengeluaran,
        metodeBayar: String,
        catatan: String?
    ) {
        _daftar.update { lama ->
            val idBaru = (lama.maxOfOrNull { it.id } ?: 0) + 1
            val itemBaru = Pengeluaran(
                id = idBaru,
                judul = judul.trim(),
                nominal = nominal,
                kategori = kategori,
                tanggal = "2026-12-03",
                fotoStrukUrl = null,
                catatan = catatan?.trim()?.ifBlank { null },
                status = StatusPengeluaran.Tercatat(metodeBayar.trim().ifBlank { "Tunai" })
            )
            listOf(itemBaru) + lama
        }
    }

    fun reset() {
        _daftar.value = daftarPengeluaranContoh
    }
}
