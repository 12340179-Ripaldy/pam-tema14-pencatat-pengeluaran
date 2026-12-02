package id.ac.itera.pencatatpengeluaran.data

import id.ac.itera.pencatatpengeluaran.model.KategoriPengeluaran
import id.ac.itera.pencatatpengeluaran.model.Pengeluaran
import id.ac.itera.pencatatpengeluaran.model.StatusPengeluaran

private val kategoriMakan = KategoriPengeluaran(1, "Makan & Minum", 900_000L)
private val kategoriTransport = KategoriPengeluaran(2, "Transportasi", 300_000L)
private val kategoriAkademik = KategoriPengeluaran(3, "Akademik", 250_000L)
private val kategoriKos = KategoriPengeluaran(4, "Kebutuhan Kos", 500_000L)
private val kategoriLain = KategoriPengeluaran(5, "Lainnya", 200_000L)

val daftarPengeluaranContoh: List<Pengeluaran> = listOf(
    Pengeluaran(
        id = 1,
        judul = "Sarapan nasi uduk depan gerbang",
        nominal = 12_000L,
        kategori = kategoriMakan,
        tanggal = "2026-11-26",
        status = StatusPengeluaran.Tercatat("Tunai")
    ),
    Pengeluaran(
        id = 2,
        judul = "Isi bensin Pertalite",
        nominal = 35_000L,
        kategori = kategoriTransport,
        tanggal = "2026-11-26",
        fotoStrukUrl = "struk_spbu_02.jpg",
        status = StatusPengeluaran.Tercatat("QRIS")
    ),
    Pengeluaran(
        id = 3,
        judul = "Fotokopi modul praktikum PAM",
        nominal = 18_500L,
        kategori = kategoriAkademik,
        tanggal = "2026-11-27",
        fotoStrukUrl = "struk_fc_03.jpg",
        catatan = "Jilid softcover",
        status = StatusPengeluaran.Tercatat("Tunai")
    ),
    Pengeluaran(
        id = 4,
        judul = "Beli galon air mineral",
        nominal = 22_000L,
        kategori = kategoriKos,
        tanggal = "2026-11-27",
        status = StatusPengeluaran.Tercatat("Tunai")
    ),
    Pengeluaran(
        id = 5,
        judul = "Makan malam pecel lele",
        nominal = 20_000L,
        kategori = kategoriMakan,
        tanggal = "2026-11-28",
        status = StatusPengeluaran.Dibatalkan("Salah input dobel")
    ),
    Pengeluaran(
        id = 6,
        judul = "Token listrik kamar kos",
        nominal = 100_000L,
        kategori = kategoriKos,
        tanggal = "2026-11-28",
        fotoStrukUrl = "struk_pln_06.jpg",
        status = StatusPengeluaran.Tercatat("Transfer Bank")
    ),
    Pengeluaran(
        id = 7,
        judul = "Kopi susu di kantin GKU",
        nominal = 15_000L,
        kategori = kategoriMakan,
        tanggal = "2026-11-29",
        status = StatusPengeluaran.Tercatat("QRIS")
    ),
    Pengeluaran(
        id = 8,
        judul = "Print laporan tugas akhir",
        nominal = 24_000L,
        kategori = kategoriAkademik,
        tanggal = "2026-11-30",
        catatan = "Cetak warna 12 halaman",
        status = StatusPengeluaran.Tercatat("QRIS")
    ),
    Pengeluaran(
        id = 9,
        judul = "Servis ganti oli motor",
        nominal = 65_000L,
        kategori = kategoriTransport,
        tanggal = "2026-12-01",
        fotoStrukUrl = "struk_bengkel_09.jpg",
        status = StatusPengeluaran.Tercatat("Tunai")
    ),
    Pengeluaran(
        id = 10,
        judul = "Kuota internet bulanan",
        nominal = 55_000L,
        kategori = kategoriLain,
        tanggal = "2026-12-01",
        status = StatusPengeluaran.Draf
    ),
    Pengeluaran(
        id = 11,
        judul = "Makan siang ayam geprek BKL",
        nominal = 18_000L,
        kategori = kategoriMakan,
        tanggal = "2026-12-02",
        catatan = "Tambah es teh manis",
        status = StatusPengeluaran.Tercatat("QRIS")
    ),
    Pengeluaran(
        id = 12,
        judul = "Beli pulpen dan buku catatan",
        nominal = 27_000L,
        kategori = kategoriAkademik,
        tanggal = "2026-12-02",
        fotoStrukUrl = "struk_atk_12.jpg",
        status = StatusPengeluaran.Draf
    )
)
