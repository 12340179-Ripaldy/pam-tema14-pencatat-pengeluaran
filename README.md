# Pencatat Pengeluaran Mahasiswa (Tema 14)

Proyek Pengembangan Aplikasi Mobile (IF25-22017) — Teknik Informatika ITERA.

## Informasi Kelompok
- **Tema:** 14 — Pencatat Pengeluaran Mahasiswa
- **Fitur Platform:** Kamera (foto struk transaksi)
- **Anggota:**
  - **Ripaldy Saputra Lumbantoruan** — NIM `123140179` *(Ketua & Pengembang)*

## Struktur Branch
- `Tugas1` — Checkpoint Minggu 1 (inisialisasi proyek KMP, nama tema, info platform `expect`/`actual`, identitas pengembang).
- `Tugas2` — Checkpoint Minggu 2 (model data `Pengeluaran`, `KategoriPengeluaran`, `StatusPengeluaran`, `Sumber<T>`, `SumberPengeluaranPalsu`, runner konsol, dan unit test).
- `Tugas3` — Checkpoint Minggu 3 (layar daftar `LazyColumn`, 12 data contoh, `KartuPengeluaran`, `LabelStatusPengeluaran`, pengolahan koleksi `filter` + `sortedByDescending`, dan FAB `+`).
- `Tugas4` — Checkpoint Minggu 4 (form tambah pengeluaran stateless `KolomTeks`, `FormPengeluaranUiState`, `FormPengeluaranViewModel`, `PenyimpananPengeluaran` dengan `StateFlow`, dan integrasi ke layar daftar).
- `main` — versi gabungan terbaru hingga Checkpoint 4.

## Checkpoint Minggu 1
- Inisialisasi proyek Kotlin Multiplatform (Android, iOS, Desktop) dengan Compose Multiplatform.
- Judul aplikasi sesuai Tema 14 lengkap dengan informasi platform melalui `expect` dan `actual` (`getPlatform()`).
- Informasi pengembang (nama dan NIM) pada kartu Tentang di layar utama.

![Tangkapan Layar Checkpoint 1 Desktop](screenshots/checkpoint1_desktop.png)

## Checkpoint Minggu 2
- Model data di `shared/src/commonMain/kotlin/id/ac/itera/pencatatpengeluaran/model/`:
  - `Pengeluaran` (`data class` utama dengan kolom opsional nullable `fotoStrukUrl: String?` dan `catatan: String?`, serta extension `ringkas()` dan `adaStruk()`).
  - `KategoriPengeluaran` (`data class` pendukung).
  - `StatusPengeluaran` (`sealed class` dengan cabang `Draf`, `Tercatat`, dan `Dibatalkan`, serta extension `label()`).
- Sumber data palsu di `shared/src/commonMain/kotlin/id/ac/itera/pencatatpengeluaran/data/Sumber.kt`:
  - `interface Sumber<T>` dan `SumberPengeluaranPalsu` menggunakan `delay` dan `Flow` perubahan status dengan `copy(status = ...)`.
- Runner konsol `MainRunner.kt` dan unit test `SumberPengeluaranTest.kt`.

### Contoh Keluaran Konsol (Checkpoint 2)
```text
Ambil: #1 Makan siang kantin BKL - Rp18000 [Makan & Minum] (2026-12-02) | Draf
Pantau: #1 Makan siang kantin BKL - Rp18000 [Makan & Minum] (2026-12-02) | Draf
Pantau: #1 Makan siang kantin BKL - Rp18000 [Makan & Minum] (2026-12-02) | Tercatat (QRIS)
Pantau: #1 Makan siang kantin BKL - Rp18000 [Makan & Minum] (2026-12-02) | Dibatalkan: Salah input nominal
```

## Checkpoint Minggu 3
- Daftar 12 data contoh di `shared/src/commonMain/kotlin/id/ac/itera/pencatatpengeluaran/data/DataContohPengeluaran.kt`.
- Komponen UI di `shared/src/commonMain/kotlin/id/ac/itera/pencatatpengeluaran/ui/`:
  - `LabelStatusPengeluaran.kt` — lencana warna status berdasarkan `StatusPengeluaran`.
  - `KartuPengeluaran.kt` — kartu transaksi reusable dengan format Rupiah, kategori, tanggal, catatan/struk, serta parameter `ringkas` dan `onKlik`.
  - `LayarDaftarPengeluaran.kt` — layar utama dengan ringkasan total pengeluaran aktif, `LazyColumn` ber-`key`, pengolahan koleksi (`filter` mengecualikan status `Dibatalkan` dan `sortedByDescending` mengurutkan transaksi terbaru di atas), serta `FloatingActionButton` `+`.

![Tangkapan Layar Checkpoint 3 Desktop](screenshots/checkpoint3_desktop.png)

## Checkpoint Minggu 4
- Penyimpanan terpusat `PenyimpananPengeluaran.kt` menggunakan `MutableStateFlow` private dan `StateFlow` publik agar daftar transaksi otomatis diperbarui.
- Komponen input stateless `KolomTeks.kt` yang dipakai ulang untuk judul, nominal, metode pembayaran, dan catatan (state hoisting).
- Arsitektur MVVM di `FormPengeluaranUiState.kt`, `FormPengeluaranViewModel.kt`, dan `FormPengeluaranScreen.kt` dengan validasi judul minimal 3 karakter serta nominal angka lebih dari 0 sebelum tombol simpan aktif.
- Pengujian validasi dan penambahan data pada `FormPengeluaranViewModelTest.kt`.

### Tangkapan Layar Form Tambah Pengeluaran
![Tangkapan Layar Form Checkpoint 4](screenshots/checkpoint4_form.png)

### Tangkapan Layar Daftar Setelah Data Ditambahkan
![Tangkapan Layar Daftar Baru Checkpoint 4](screenshots/checkpoint4_daftar_baru.png)

## Pembagian Kerja
- **Ripaldy Saputra Lumbantoruan (`123140179`)**: Inisialisasi proyek KMP, model data & sumber `Flow`, layar daftar `LazyColumn`, form tambah berbasis MVVM + `StateFlow`, pengujian unit test, dan dokumentasi `README.md`.

## Cara Menjalankan
- **Desktop:**
  ```bash
  ./gradlew :desktopApp:run
  ```
- **Unit Test:**
  ```bash
  ./gradlew :shared:jvmTest
  ```
- **Android Debug APK:**
  ```bash
  ./gradlew :androidApp:assembleDebug
  ```
