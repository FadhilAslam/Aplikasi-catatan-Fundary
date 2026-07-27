# Fundary — Personal Finance Assessment

Fundary adalah aplikasi pencatatan keuangan offline-first yang dibuat khusus untuk project assessment Android. Project ini menggunakan Kotlin, Jetpack Compose, Room, DataStore, reactive `Flow`, Material 3, serta arsitektur berlapis yang mudah diuji dan dikembangkan.

## Identitas project

| Item | Nilai |
| --- | --- |
| App name | Fundary |
| Application ID / bundle | `com.mfadhilaslam0052_assesment` |
| Bahasa | English dan Bahasa Indonesia |
| Minimum SDK | API 23 |
| Target / Compile SDK | API 36 |
| UI | 100% Jetpack Compose |
| Database | Room, lokal dan reaktif |
| Preferences | Jetpack DataStore |

## Fitur utama

- Dashboard keuangan dengan saldo bersih, total pemasukan, dan total pengeluaran.
- Dua tampilan transaksi: `LazyColumn` (list) dan adaptive `LazyVerticalGrid` (grid).
- Tampilan list/grid tersimpan permanen melalui DataStore.
- Pencarian realtime dan lima pilihan sorting: terbaru, terlama, nominal terbesar, nominal terkecil, dan nama.
- Form tambah dan edit dengan enam jenis input: tipe transaksi, judul, nominal, kategori, tanggal, dan catatan.
- Validasi berlapis dengan feedback Toast dan pembatasan input yang aman.
- Edit otomatis memuat seluruh data existing.
- Hapus melalui overflow menu, dilanjutkan dialog konfirmasi.
- Empty state dengan ilustrasi Compose khusus dan tombol aksi.
- FAB dengan bottom content padding sehingga item terakhir tidak tertutup.
- Per-app language switch untuk English/Bahasa Indonesia.
- Dark mode, edge-to-edge layout, responsive phone/tablet, dan dukungan rotasi.
- Dialog perlindungan ketika pengguna keluar dari form yang belum disimpan.
- Unit test validator serta instrumented test CRUD Room.

## Menjalankan project

1. Buka folder `FundaryAssessment` di Android Studio.
2. Gunakan Gradle JDK 17.
3. Tunggu Gradle Sync selesai.
4. Jalankan konfigurasi `app` pada emulator atau perangkat Android API 23 ke atas.

Atau dari terminal:

```bash
# Untuk kompilasi dan membuat APK debug:
./gradlew test assembleDebug

# Untuk kompilasi dan langsung meng-install ke HP/emulator via ADB:
./gradlew installDebug
```

APK debug akan tersedia di `app/build/outputs/apk/debug/app-debug.apk`.

## Arsitektur

```text
UI (Compose screens/components)
        ↓
FundaryViewModel + immutable UI state
        ↓
Repository interfaces/implementations
        ↓
Room DAO + Preferences DataStore
```

Semua data transaksi mengalir dari Room sebagai `Flow`, digabungkan dengan preferensi dan pencarian di ViewModel, kemudian dikoleksi secara lifecycle-aware oleh Compose. Operasi insert, update, dan delete otomatis memicu UI terbaru tanpa refresh manual.

## Struktur penting

```text
app/src/main/java/com/mfadhilaslam0052_assesment/
├── data/
│   ├── local/          # Room entity, DAO, database
│   ├── preferences/    # DataStore
│   └── repository/     # Offline repository
├── domain/
│   ├── model/          # Model dan enum domain
│   └── validation/     # Pure validation rules
└── ui/
    ├── form/           # Add/update screen
    ├── home/           # Dashboard + list/grid
    └── theme/          # Material 3 design system
```

## Mapping rubrik 100 poin

| Rubrik | Implementasi | Poin |
| --- | --- | ---: |
| Menampilkan data database | List + grid, 5 sorting, empty illustration, FAB-safe padding | 20 |
| Menyimpan input | 6 komponen input, validasi, Toast, Room insert reaktif | 15 |
| Update data | Form prefilled, validasi, Toast, Room update reaktif | 20 |
| Hapus data | Overflow menu, dialog konfirmasi, Room delete reaktif | 15 |
| Preferensi tampilan | DataStore dan menu toggle list/grid dinamis | 15 |
| Navigasi | FAB → form, item → edit, Up/back → home | 15 |
| **Total** | Semua kriteria tersedia | **100** |

Penjelasan lengkap rubrik beserta bukti kode dan urutan demo tersedia di [`RUBRIK_100_POIN.md`](RUBRIK_100_POIN.md). Traceability teknis ringkas tetap tersedia di [`docs/RUBRIC_CHECKLIST.md`](docs/RUBRIC_CHECKLIST.md), sedangkan alur demo tersedia di [`docs/DEMO_GUIDE.md`](docs/DEMO_GUIDE.md).

## Catatan demo

Database sengaja kosong pada instalasi pertama agar assessor langsung melihat empty state. Tambahkan minimal tiga transaksi ketika demo agar sorting, ringkasan, list/grid, edit, dan delete dapat ditunjukkan dengan jelas.
