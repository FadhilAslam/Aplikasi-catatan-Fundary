# Keterangan Rubrik 100 Poin — Fundary

Dokumen ini saya buat untuk memudahkan dosen/assessor mencocokkan setiap butir penilaian dengan fitur yang ada di aplikasi dan lokasi implementasinya di source code.

## Identitas project

| Item | Keterangan |
| --- | --- |
| Nama aplikasi | Fundary |
| Application ID / bundle | `com.mfadhilaslam0052_assesment` |
| Bahasa pemrograman | Kotlin |
| UI | Jetpack Compose + Material 3 |
| Database lokal | Room Persistence Library |
| Penyimpanan preferensi | Preferences DataStore |
| Minimum SDK | API 23 |
| Bahasa aplikasi | English dan Bahasa Indonesia |

## Ringkasan nilai

| No. | Bagian penilaian | Poin maksimum | Status implementasi |
| ---: | --- | ---: | --- |
| 1 | Menampilkan data database dalam bentuk list/grid | 20 | Terpenuhi |
| 2 | Menyimpan input pengguna ke database | 15 | Terpenuhi |
| 3 | Meng-update data di database | 20 | Terpenuhi |
| 4 | Menghapus data dari database | 15 | Terpenuhi |
| 5 | Menyimpan preferensi pengguna terkait tampilan | 15 | Terpenuhi |
| 6 | Navigasi antar-screen | 15 | Terpenuhi |
|  | **Total** | **100** | **Semua butir sudah diimplementasikan** |

## 1. Menampilkan data dari database — 20 poin

### a. List item minimal terdiri dari dua komponen

Setiap item transaksi memuat ikon kategori, judul, kategori, tanggal, nominal, dan overflow menu. Data bisa ditampilkan sebagai `LazyColumn` atau `LazyVerticalGrid`, jadi komponen item lebih dari batas minimal.

**Bukti kode:**

- `ui/home/HomeScreen.kt` → `TransactionListCard()`
- `ui/home/HomeScreen.kt` → `TransactionGridCard()`
- `ui/home/HomeScreen.kt` → `CategoryBadge()`

### b. Data pada list diurutkan berdasarkan kriteria tertentu

Pengguna dapat memilih lima kriteria: terbaru, terlama, nominal terbesar, nominal terkecil, dan nama A–Z. Pengurutan dilakukan pada state sebelum data ditampilkan.

**Bukti kode:**

- `domain/model/Transaction.kt` → enum `SortOrder`
- `ui/FundaryViewModel.kt` → `SortOrder.comparator()`
- `ui/home/HomeScreen.kt` → `SortMenu()`

### c. Empty state memiliki gambar dan teks

Saat database masih kosong atau pencarian tidak menemukan data, aplikasi menampilkan ilustrasi dompet dari Compose Canvas, judul, deskripsi, serta tombol aksi.

**Bukti kode:**

- `ui/home/HomeScreen.kt` → `EmptyState()`
- `ui/home/HomeScreen.kt` → `EmptyWalletIllustration()`

### d. Item terakhir tidak tertutup FAB

Konten list dan grid menggunakan bottom content padding `120.dp`. Ruang ini menjaga item terakhir tetap bisa di-scroll sampai berada di atas FAB.

**Bukti kode:**

- `ui/home/HomeScreen.kt` → `TransactionListContent()`
- `ui/home/HomeScreen.kt` → `TransactionGridContent()`

## 2. Menyimpan input pengguna ke database — 15 poin

### a. Input pengguna terdiri dari minimal dua jenis komponen

Form menggunakan beberapa jenis komponen: segmented button untuk tipe transaksi, text field untuk judul dan nominal, exposed dropdown untuk kategori, date picker, serta text area untuk catatan.

**Bukti kode:**

- `ui/form/TransactionFormScreen.kt` → `TransactionFormScreen()`
- `ui/form/TransactionFormScreen.kt` → `TransactionTypeSelector()`
- `ui/form/TransactionFormScreen.kt` → `CategorySelector()`
- `ui/form/TransactionFormScreen.kt` → `DateSelector()`

### b. Sanity check dan feedback menggunakan Toast

Sebelum disimpan, input dicek untuk judul terlalu pendek, nominal nol/negatif, nominal melewati batas, tanggal masa depan, dan catatan terlalu panjang. Error diterjemahkan menjadi pesan yang ditampilkan melalui Toast.

**Bukti kode:**

- `domain/validation/TransactionValidator.kt` → `validate()`
- `ui/FundaryViewModel.kt` → `saveTransaction()`
- `ui/form/TransactionFormScreen.kt` → penanganan `SaveResult.Invalid`
- `ui/UiFormatters.kt` → `ValidationError.messageRes()`

### c. Setelah disimpan, data otomatis muncul pada list

Data baru disimpan dengan Room. `TransactionDao.observeAll()` mengembalikan `Flow`, sehingga perubahan database otomatis dipancarkan ke ViewModel dan UI tanpa tombol refresh.

**Bukti kode:**

- `data/local/TransactionDao.kt` → `insert()` dan `observeAll()`
- `data/repository/OfflineTransactionRepository.kt` → `save()`
- `ui/FundaryViewModel.kt` → `uiState`

## 3. Meng-update data di database — 20 poin

### a. Form update berisi data existing

Saat item transaksi diklik, ID transaksi dikirim ke route form. Data tersebut diamati dari Room dan digunakan untuk mengisi tipe, judul, nominal, kategori, tanggal, dan catatan.

**Bukti kode:**

- `ui/FundaryApp.kt` → route `Destination.FORM`
- `ui/FundaryViewModel.kt` → `observeTransaction()`
- `ui/form/TransactionFormScreen.kt` → `TransactionFormRoute()` dan `TransactionFormScreen()`

### b. Data input dapat diperbarui

Repository membedakan insert dan update berdasarkan keberadaan ID. Pada update, ID dan `createdAt` tetap dipertahankan, sedangkan isi transaksi dan `updatedAt` diperbarui.

**Bukti kode:**

- `data/repository/OfflineTransactionRepository.kt` → `save()`
- `data/local/TransactionDao.kt` → `update()`

### c. Sanity check update dan feedback Toast

Tambah dan update melewati validator yang sama. Kalau input tidak valid, data tidak dikirim ke Room dan pengguna langsung menerima Toast sesuai jenis kesalahannya.

**Bukti kode:**

- `domain/validation/TransactionValidator.kt` → `validate()`
- `ui/FundaryViewModel.kt` → `saveTransaction()`
- `ui/form/TransactionFormScreen.kt` → penanganan hasil simpan

### d. Setelah disimpan, list otomatis ter-update

`TransactionDao.update()` memicu invalidation Room. Flow daftar mengirim data terbaru dan Compose melakukan recomposition otomatis.

**Bukti kode:**

- `data/local/TransactionDao.kt` → `update()` dan `observeAll()`
- `data/repository/OfflineTransactionRepository.kt` → `observeTransactions()`

## 4. Menghapus data dari database — 15 poin

### a. Menu hapus disembunyikan dalam overflow menu

Aksi hapus tidak memenuhi tampilan card. Tombol tiga titik membuka dropdown menu yang berisi aksi Delete/Hapus.

**Bukti kode:** `ui/home/HomeScreen.kt` → `TransactionOptionsButton()`.

### b. Dialog konfirmasi sebelum menghapus

Setelah menu hapus dipilih, `AlertDialog` menampilkan judul transaksi serta tombol batal dan konfirmasi. Data baru dihapus setelah pengguna menekan konfirmasi.

**Bukti kode:** `ui/home/HomeScreen.kt` → `DeleteTransactionDialog()`.

### c. Data otomatis hilang dari list

DAO menghapus entity dari Room. Flow langsung memancarkan daftar baru sehingga item hilang dari list/grid tanpa refresh manual.

**Bukti kode:**

- `ui/FundaryViewModel.kt` → `deleteTransaction()`
- `data/repository/OfflineTransactionRepository.kt` → `delete()`
- `data/local/TransactionDao.kt` → `delete()`

## 5. Menyimpan preferensi tampilan — 15 poin

### a. Preferensi disimpan menggunakan DataStore

Mode list/grid, visibilitas saldo, dan pilihan sorting disimpan secara lokal menggunakan Preferences DataStore. Nilai default juga disiapkan untuk instalasi pertama.

**Bukti kode:** `data/preferences/UserPreferencesRepository.kt`.

### b. Preferensi diubah menggunakan menu dinamis (toggle)

Overflow app bar menampilkan aksi dinamis: saat mode list aktif tertulis pindah ke grid, dan saat mode grid aktif tertulis pindah ke list.

**Bukti kode:**

- `ui/home/HomeScreen.kt` → `FundaryTopBar()`
- `ui/FundaryViewModel.kt` → `toggleViewMode()`

### c. Tampilan berubah sesuai preferensi

Nilai `ViewMode` menentukan apakah home menggunakan `TransactionListContent()` atau `TransactionGridContent()`. Pilihan tetap tersimpan saat aplikasi ditutup lalu dibuka lagi.

**Bukti kode:**

- `ui/home/HomeScreen.kt` → `HomeScreen()`
- `data/preferences/UserPreferencesRepository.kt` → `setViewMode()`

## 6. Navigasi antar-screen — 15 poin

### a. Tampilan utama berupa list/grid

Route awal aplikasi adalah `home`. Layar ini menampilkan ringkasan dan transaksi dalam mode list atau grid.

### b. Navigasi ke form input menggunakan FAB

FAB pada home memanggil route form dengan ID khusus transaksi baru.

### c. Navigasi ke form update dengan klik item

Card pada list/grid bersifat clickable. ID item dikirim ke form supaya data existing bisa dimuat dan diedit.

### d. Kembali ke home menggunakan tombol Up

Form memiliki tombol Up pada top app bar. System back juga didukung, termasuk dialog discard jika ada perubahan yang belum disimpan. Setelah insert/update berhasil, form otomatis kembali ke home.

**Bukti kode navigasi:**

- `ui/FundaryApp.kt` → `FundaryApp()` dan `Destination.form()`
- `ui/home/HomeScreen.kt` → FAB serta callback klik card
- `ui/form/TransactionFormScreen.kt` → tombol Up, `BackHandler`, dan callback `onNavigateUp`

## Syarat teknis project

| Syarat | Bukti | Status |
| --- | --- | --- |
| Dibuat menggunakan Kotlin di Android Studio | Seluruh source aplikasi menggunakan file `.kt` dan konfigurasi Gradle Android | Terpenuhi |
| Layout/UI menggunakan Jetpack Compose | Semua screen dan komponen menggunakan fungsi `@Composable`; tidak ada layout XML | Terpenuhi |
| Database menggunakan Room Persistence Library | `TransactionEntity`, `TransactionDao`, `FundaryDatabase`, dan repository offline | Terpenuhi |
| Minimum SDK API 23 | `app/build.gradle.kts` berisi `minSdk = 23` | Terpenuhi |

## Urutan demo singkat untuk membuktikan 100 poin

1. Buka aplikasi dalam kondisi database kosong untuk menunjukkan empty state bergambar dan FAB.
2. Tekan FAB, coba simpan judul satu huruf atau nominal nol untuk menunjukkan validasi dan Toast.
3. Isi transaksi valid lalu simpan; tunjukkan data dan ringkasan langsung berubah.
4. Tambahkan beberapa data, lalu coba sorting dan toggle list/grid.
5. Tutup dan buka aplikasi untuk menunjukkan preferensi grid/list tetap tersimpan.
6. Klik satu item, tunjukkan form sudah terisi, ubah data, lalu update.
7. Buka overflow item, pilih hapus, dan tunjukkan dialog konfirmasi.
8. Gunakan tombol Up untuk kembali, lalu ganti bahasa Indonesia/English dari menu app bar.

> Catatan: status “Terpenuhi” di dokumen ini menunjukkan bahwa fitur dan bukti implementasinya tersedia di project. Nilai akhir tetap mengikuti verifikasi dosen/assessor saat project dijalankan.
