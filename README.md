# 📔 Geo Moment Diary

Aplikasi buku harian digital berbasis Android yang memungkinkan pengguna mencatat momen penting dalam bentuk teks, foto (diambil langsung dari kamera), dan lokasi geografis (latitude/longitude) secara otomatis.

Dikembangkan sebagai Tugas Ujian Akhir Semester (UAS) mata kuliah Pemrograman Mobile.

---

## ✨ Fitur Utama

- **CRUD Momen** — tambah, lihat, ubah, dan hapus data momen
- **Kamera langsung** — foto hanya bisa diambil dari kamera perangkat, tidak dari galeri
- **Deteksi lokasi otomatis** — koordinat GPS terisi otomatis saat form dibuka
- **Preview foto real-time** — foto langsung tampil di form sebelum disimpan
- **Integrasi Google Maps** — tombol untuk melihat lokasi momen di peta
- **Penanganan runtime permission** — untuk akses Kamera dan Lokasi

## 🏗️ Arsitektur & Teknologi

- **Bahasa:** Kotlin
- **Pola Arsitektur:** MVVM (Model-View-ViewModel)
- **Database:** Room (SQLite)
- **UI:** Android Views (XML)
- **Lokasi:** FusedLocationProviderClient (Google Play Services)
- **Kamera:** ActivityResultContracts.TakePicture() + FileProvider
- **Image Loading:** Glide
- **Minimum SDK:** API 24 (Android 7.0)

## 📁 Struktur Proyek

```
com.example.geomomentdiary
├── data      → Momen (Entity), MomenDao, AppDatabase, MomenRepository
├── ui        → MainActivity, AddEditMomenActivity, DetailMomenActivity,
│               MomenAdapter, MomenViewModel, MomenViewModelFactory
└── utils     → LocationHelper, FileUtils
```

## 📱 Tampilan Aplikasi

| Halaman Utama | Form Tambah Momen | Halaman Detail |
|---|---|---|
| Daftar seluruh momen tersimpan | Ambil foto, isi teks, lokasi otomatis | Info lengkap + Edit/Hapus/Lihat Peta |

## 🔗 Tautan Terkait

- 🎥 **Video Demo Aplikasi:** [Tonton di TikTok](https://vt.tiktok.com/ZSXRS2CDb/)
- 📄 **Laporan & Dokumentasi Lengkap:** [Buka di Google Drive](https://drive.google.com/drive/folders/1eqg10KGMiEnAbwqFqNIQ4cvnBOjetRSj)

## 👩‍💻 Disusun oleh

Nisya — Program Studi Sistem Komputer / Teknologi Informasi
