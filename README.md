# Pencatat Pengeluaran Mahasiswa (Tema 14)

Proyek Pengembangan Aplikasi Mobile (IF25-22017) — Teknik Informatika ITERA.

## Informasi Kelompok
- **Tema:** 14 — Pencatat Pengeluaran Mahasiswa
- **Fitur Platform:** Kamera (foto struk transaksi)
- **Anggota:**
  - **Ripaldy Saputra Lumbantoruan** — NIM `123140179` *(Ketua & Pengembang)*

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

### Pembagian Kerja
- **Ripaldy Saputra Lumbantoruan (`123140179`)**: Model data (`Pengeluaran`, `KategoriPengeluaran`, `StatusPengeluaran`), kontrak `Sumber<T>` & `SumberPengeluaranPalsu`, runner konsol, pengujian unit test, dan dokumentasi `README.md`.

### Contoh Keluaran Konsol
```text
Ambil: #1 Makan siang kantin BKL - Rp18000 [Makan & Minum] (2026-12-02) | Draf
Pantau: #1 Makan siang kantin BKL - Rp18000 [Makan & Minum] (2026-12-02) | Draf
Pantau: #1 Makan siang kantin BKL - Rp18000 [Makan & Minum] (2026-12-02) | Tercatat (QRIS)
Pantau: #1 Makan siang kantin BKL - Rp18000 [Makan & Minum] (2026-12-02) | Dibatalkan: Salah input nominal
```

## Cara Menjalankan
- **Desktop:**
  ```bash
  ./gradlew :desktopApp:run
  ```
- **Unit Test Checkpoint 2:**
  ```bash
  ./gradlew :shared:jvmTest
  ```
- **Android Debug APK:**
  ```bash
  ./gradlew :androidApp:assembleDebug
  ```
