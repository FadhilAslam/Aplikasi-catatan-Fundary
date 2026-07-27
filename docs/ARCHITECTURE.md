# Architecture Notes

## Prinsip

- **Single source of truth:** Room untuk transaksi dan DataStore untuk preferensi.
- **Unidirectional data flow:** event UI masuk ke ViewModel; state immutable kembali ke Compose.
- **Offline-first:** aplikasi tidak meminta permission internet dan seluruh fitur tetap berjalan lokal.
- **Reactive UI:** insert/update/delete menginvalidasi query Room dan langsung memperbarui dashboard.
- **Stable domain values:** enum disimpan sebagai key bahasa-independen; label diterjemahkan di UI.
- **Defensive persistence:** nilai enum tak dikenal dari database memiliki fallback yang aman.

## Lapisan

### Data

`TransactionEntity`, `TransactionDao`, dan `FundaryDatabase` menangani SQLite melalui Room. `UserPreferencesRepository`
menangani view mode, sort order, dan visibilitas balance melalui DataStore.

### Domain

Model domain tidak bergantung pada Compose. `TransactionValidator` adalah pure Kotlin sehingga cepat diuji tanpa emulator.

### UI

`FundaryViewModel` menggabungkan transaksi, preferensi, search query, sorting, dan perhitungan ringkasan menjadi satu `HomeUiState`. 
Screen mengoleksi state dengan `collectAsStateWithLifecycle()` untuk menghindari kerja ketika UI tidak aktif.

## Keputusan performa

- Nominal uang memakai `Long`, bukan floating point.
- Lazy list/grid memakai stable key `Transaction.id`.
- Query database diekspos sebagai `Flow`; tidak ada polling.
- ViewModel memakai `stateIn` dan `WhileSubscribed(5_000)`.
- R8 dan resource shrinking aktif untuk release build.
- Gradle configuration cache, parallel build, dan build cache aktif.
