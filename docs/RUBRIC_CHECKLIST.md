# Rubric Traceability — Fundary

Dokumen ini memetakan setiap syarat assessment ke perilaku aplikasi dan lokasi implementasinya.

## 1. Menampilkan data database — 20 poin

- `TransactionDao.observeAll()` menyediakan data Room sebagai `Flow`.
- `HomeScreen` menggunakan `LazyColumn` pada mode list dan adaptive `LazyVerticalGrid` pada mode grid.
- `SortOrder` menyediakan lima kriteria dan diproses di `FundaryViewModel`.
- `EmptyState` menampilkan ilustrasi wallet yang digambar langsung dengan Compose Canvas beserta teks dan CTA.
- List/grid memakai bottom content padding `120.dp`; item terakhir tetap terlihat di atas FAB.

Lokasi utama:

- `data/local/TransactionDao.kt`
- `ui/FundaryViewModel.kt`
- `ui/home/HomeScreen.kt`

## 2. Menyimpan input — 15 poin

- Form memiliki tipe transaksi, judul, nominal, kategori, tanggal, dan catatan.
- `TransactionValidator` memeriksa judul, nominal, batas nominal, tanggal masa depan, dan panjang catatan.
- Error disampaikan melalui Toast.
- Data disimpan oleh `OfflineTransactionRepository.save()` menggunakan `TransactionDao.insert()`.
- Karena daftar mengamati Room `Flow`, data baru langsung muncul otomatis.

Lokasi utama:

- `ui/form/TransactionFormScreen.kt`
- `domain/validation/TransactionValidator.kt`
- `data/repository/OfflineTransactionRepository.kt`

## 3. Update data — 20 poin

- Klik card transaksi membuka route form dengan `transactionId`.
- Data existing diambil melalui `observeTransaction(id)` dan seluruh field diprefill.
- Validasi yang sama tetap dijalankan saat update dan error tetap memakai Toast.
- Repository mempertahankan `createdAt`, mengubah `updatedAt`, lalu memanggil `TransactionDao.update()`.
- Room `Flow` langsung mengirim hasil terbaru ke daftar.

Lokasi utama:

- `ui/FundaryApp.kt`
- `ui/form/TransactionFormScreen.kt`
- `data/repository/OfflineTransactionRepository.kt`

## 4. Menghapus data — 15 poin

- Setiap list/grid card memiliki overflow menu.
- Menu Delete membuka `AlertDialog` konfirmasi yang menyebut judul transaksi.
- Konfirmasi memanggil repository dan `TransactionDao.delete()`.
- Daftar otomatis kehilangan item karena invalidation Room.

Lokasi utama: `ui/home/HomeScreen.kt` dan `data/local/TransactionDao.kt`.

## 5. Preferensi tampilan — 15 poin

- `UserPreferencesRepository` menggunakan Preferences DataStore.
- View mode, sorting, dan visibilitas saldo dipersist secara lokal.
- Overflow app bar menampilkan label dinamis “Switch to grid/list view”.
- Pilihan tersebut mengganti komponen utama antara `LazyColumn` dan `LazyVerticalGrid`.

Lokasi utama: `data/preferences/UserPreferencesRepository.kt` dan `ui/home/HomeScreen.kt`.

## 6. Navigasi — 15 poin

- FAB menavigasi dari home ke form input baru.
- Klik card menavigasi ke form update dengan ID transaksi.
- Tombol Up pada top app bar dan system back kembali ke home.
- Setelah insert/update berhasil, form otomatis `popBackStack()` ke home.
- Jika ada perubahan belum disimpan, system back/Up dilindungi dialog discard.

Lokasi utama: `ui/FundaryApp.kt` dan `ui/form/TransactionFormScreen.kt`.

## Syarat teknis

| Syarat | Status |
| --- | --- |
| Kotlin di Android Studio | Terpenuhi |
| Jetpack Compose | Terpenuhi, tidak ada layout XML |
| Room Persistence Library | Terpenuhi |
| Minimum SDK API 23 | Terpenuhi (`minSdk = 23`) |
