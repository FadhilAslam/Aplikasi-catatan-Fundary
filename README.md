# Fundary — Personal Finance Android App

Fundary adalah aplikasi pencatatan keuangan pribadi berbasis Android dengan pendekatan *offline-first*. Aplikasi ini membantu pengguna mencatat pemasukan dan pengeluaran harian secara cepat, terstruktur, dan reaktif tanpa bergantung pada koneksi internet.

## Tangkapan Layar

| Dashboard & Daftar Transaksi | Tambah / Edit Transaksi |
<img width="373" height="730" alt="image" src="https://github.com/user-attachments/assets/06446825-a25e-4cd9-9474-8dd505bf345b" />
<img width="370" height="813" alt="image" src="https://github.com/user-attachments/assets/ac250360-a446-4bd9-bc8d-a4069cf66884" />
<img width="390" height="836" alt="image" src="https://github.com/user-attachments/assets/c51bb106-d6a5-47a6-adbf-e50e8ede9123" />



## Masalah
Banyak pengguna masih mencatat pemasukan dan pengeluaran secara manual atau tersebar di berbagai catatan, sehingga sulit memantau saldo bersih secara real-time, rentan lupa saat tidak ada koneksi internet, serta merepotkan saat mencari atau mengurutkan transaksi tertentu.

## Solusi
Membangun aplikasi mobile Android *offline-first* menggunakan arsitektur berlapis (**UI Compose → ViewModel → Repository → Room & DataStore**). Seluruh data transaksi mengalir secara reaktif menggunakan Kotlin `Flow` sehingga setiap perubahan (tambah, ubah, hapus, pencarian, dan sorting) langsung memperbarui ringkasan saldo dan tampilan secara otomatis tanpa *refresh* manual.

## Hasil
- **Pencatatan lengkap & aman:** Mendukung CRUD transaksi dengan validasi berlapis, dialog konfirmasi hapus, dan dialog perlindungan saat keluar dari form yang belum disimpan.
- **Pengalaman pengguna fleksibel:** Menyediakan tampilan *list* (`LazyColumn`) dan *grid* (`LazyVerticalGrid`) yang tersimpan permanen di DataStore, pencarian real-time, 5 mode sorting, *dark mode*, tata letak responsif (*phone/tablet* + rotasi), serta pergantian bahasa (English & Bahasa Indonesia) langsung di dalam aplikasi.
- **Kualitas kode teruji:** Dilengkapi *unit test* untuk validasi input serta *instrumented test* untuk operasi CRUD Room.

## Teknologi yang Digunakan
| Kategori | Teknologi |
| :--- | :--- |
| Bahasa Pemrograman | Kotlin |
| UI Framework | 100% Jetpack Compose, Material 3 (Edge-to-Edge) |
| Database Lokal | Room Database + Reactive `Flow` |
| Penyimpanan Preferensi | Jetpack DataStore |
| Arsitektur | Layered Architecture (MVVM + Repository Pattern) |
| Build & Platform | Gradle Kotlin DSL, Minimum SDK API 23, Target/Compile SDK API 36 |
| Testing | Unit Test (Validator) & Instrumented Test (Room CRUD) |

## Cara Menjalankan

### Melalui Android Studio
1. Clone repositori ini:
   ```bash
   git clone [https://github.com/FadhilAslam/Aplikasi-catatan-Fundary.git](https://github.com/FadhilAslam/Aplikasi-catatan-Fundary.git)
   ```
2. Buka folder proyek di **Android Studio**.
3. Pastikan proyek menggunakan **Gradle JDK 17**, lalu tunggu hingga **Gradle Sync** selesai.
4. Jalankan konfigurasi `app` pada emulator atau perangkat Android (minimal API 23).

### Melalui Terminal
```bash
# Kompilasi, jalankan test, dan buat APK debug:
./gradlew test assembleDebug

# Kompilasi dan langsung install ke HP/emulator via ADB:
./gradlew installDebug
```
Hasil APK debug akan tersedia di `app/build/outputs/apk/debug/app-debug.apk`.

## Arsitektur & Struktur Proyek
```text
UI (Compose screens/components)
        ↓
FundaryViewModel + immutable UI state
        ↓
Repository interfaces/implementations
        ↓
Room DAO + Preferences DataStore
```

```text
app/src/main/java/com/mfadhilaslam0052_assesment/
├── data/
│   ├── local/          # Room entity, DAO, database
│   ├── preferences/    # Jetpack DataStore
│   └── repository/     # Offline repository
├── domain/
│   ├── model/          # Model dan enum domain
│   └── validation/     # Pure validation rules
└── ui/
    ├── form/           # Add/update screen
    ├── home/           # Dashboard + list/grid
    └── theme/          # Material 3 design system
```

> **Catatan Demo:** Database sengaja dimulai dalam keadaan kosong pada instalasi pertama agar *empty state* terlihat. Tambahkan minimal 3 transaksi untuk mencoba fitur ringkasan saldo, pencarian, sorting, tampilan list/grid, edit, dan hapus.
