package id.ac.itera.pencatatpengeluaran.data

import id.ac.itera.pencatatpengeluaran.model.KategoriPengeluaran
import id.ac.itera.pencatatpengeluaran.model.Pengeluaran
import id.ac.itera.pencatatpengeluaran.model.StatusPengeluaran
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

interface Sumber<T> {
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T>
}

class SumberPengeluaranPalsu : Sumber<Pengeluaran> {

    private fun contohPengeluaran(id: Int): Pengeluaran {
        val kategoriMakan = KategoriPengeluaran(
            id = 1,
            nama = "Makan & Minum",
            batasBulanan = 900_000L
        )
        return Pengeluaran(
            id = id,
            judul = "Makan siang kantin BKL",
            nominal = 18_000L,
            kategori = kategoriMakan,
            tanggal = "2026-12-02",
            fotoStrukUrl = null,
            catatan = "Ayam geprek + es teh",
            status = StatusPengeluaran.Draf
        )
    }

    override suspend fun ambil(id: Int): Pengeluaran {
        delay(500)
        return contohPengeluaran(id)
    }

    override fun pantau(id: Int): Flow<Pengeluaran> = flow {
        val awal = contohPengeluaran(id)
        emit(awal)
        delay(500)
        emit(awal.copy(status = StatusPengeluaran.Tercatat("QRIS")))
        delay(500)
        emit(awal.copy(status = StatusPengeluaran.Dibatalkan("Salah input nominal")))
    }
}
