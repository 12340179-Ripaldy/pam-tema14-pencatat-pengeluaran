package id.ac.itera.pencatatpengeluaran.model

data class Pengeluaran(
    val id: Int,
    val judul: String,
    val nominal: Long,
    val kategori: KategoriPengeluaran,
    val tanggal: String,
    val fotoStrukUrl: String? = null,
    val catatan: String? = null,
    val status: StatusPengeluaran = StatusPengeluaran.Draf
)

fun Pengeluaran.ringkas(): String =
    "#$id $judul - Rp$nominal [${kategori.nama}] ($tanggal) | ${status.label()}"

fun Pengeluaran.adaStruk(): Boolean = !fotoStrukUrl.isNullOrBlank()
