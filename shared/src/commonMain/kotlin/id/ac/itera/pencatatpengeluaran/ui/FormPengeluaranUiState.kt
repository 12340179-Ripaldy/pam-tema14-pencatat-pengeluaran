package id.ac.itera.pencatatpengeluaran.ui

import id.ac.itera.pencatatpengeluaran.data.daftarKategoriPengeluaran
import id.ac.itera.pencatatpengeluaran.model.KategoriPengeluaran

data class FormPengeluaranUiState(
    val judul: String = "",
    val nominalTeks: String = "",
    val kategori: KategoriPengeluaran = daftarKategoriPengeluaran.first(),
    val metodeBayar: String = "QRIS",
    val catatan: String = "",
    val sedangMenyimpan: Boolean = false,
    val pesan: String? = null
) {
    val nominalAngka: Long?
        get() = nominalTeks.trim().toLongOrNull()

    val errorJudul: String?
        get() = if (judul.isNotEmpty() && judul.trim().length < 3) "Judul minimal 3 karakter" else null

    val errorNominal: String?
        get() = if (nominalTeks.isNotEmpty() && (nominalAngka == null || nominalAngka!! <= 0L)) {
            "Nominal harus berupa angka lebih dari 0"
        } else {
            null
        }

    val bisaSimpan: Boolean
        get() = judul.trim().length >= 3 &&
            (nominalAngka ?: 0L) > 0L &&
            metodeBayar.isNotBlank() &&
            !sedangMenyimpan
}
