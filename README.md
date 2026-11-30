# AnimeShiki Android project

Tema: Dark Purple. Nama: AnimeShiki.

## Build APK
1. Buka folder project ini menggunakan Android Studio.
2. Pastikan Android SDK Platform 35 terpasang.
3. Tunggu Gradle Sync selesai.
4. Pilih Build > Build Bundle(s) / APK(s) > Build APK(s).
5. APK debug akan muncul di `app/build/outputs/apk/debug/app-debug.apk`.

## API
Menggunakan base endpoint `https://api.axai.my.id/api/anime/samehadaku/` dan API key yang diberikan. Endpoint search memakai parameter `query`, detail memakai `url`; jika dokumentasi API memakai nama parameter berbeda, sesuaikan di `index.html`.

## Catatan
Versi ini adalah katalog anime: beranda, search, terbaru, ongoing, completed, batch, list, jadwal, detail metadata, riwayat, dan favorit. Tidak mengintegrasikan pemutar/tautan streaming dari sumber yang tidak terverifikasi hak penayangannya. Gunakan sumber video resmi berlisensi untuk menonton.
