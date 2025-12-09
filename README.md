# web_higo.id — UI Test Automation (Selenium, TestNG, Gradle)

Automasi pengujian UI untuk situs https://higo.id/ menggunakan Selenium WebDriver (Firefox/Gecko), TestNG, dan Gradle. Proyek ini menerapkan Page Object Model (POM) untuk menjaga test yang modular dan mudah dirawat.

## Teknologi
- Java
- Gradle
- Selenium Java 4
- TestNG 7
- Firefox + GeckoDriver

## Prasyarat
- Java 8+ terpasang (`java -version`)
- Firefox terpasang
- GeckoDriver tersedia di path `Driver/geckodriver.exe` (sudah disertakan untuk Windows)
- Koneksi internet (test membuka https://higo.id/)

## Struktur Proyek
```
web_higo.id/
├─ build.gradle
├─ settings.gradle
├─ Driver/
│  └─ geckodriver.exe
├─ src/
│  ├─ main/java/
│  │  ├─ core/
│  │  │  ├─ BaseTest.java
│  │  │  └─ DriverManager.java
│  │  └─ pages/
│  │     ├─ BasePage.java
│  │     ├─ HomePage.java
│  │     ├─ ContactUsPage.java
│  │     ├─ HigoSpotPage.java
│  │     ├─ IntegratedDigitalAgencyPage.java
│  │     └─ WifiAdvertisingPage.java
│  └─ test/java/
│     ├─ runner/
│     │  └─ testng.xml
│     └─ tests/
│        └─ HomePageTest.java
└─ build/ (hasil build & laporan)
```

## Konfigurasi Penting
- Inisialisasi driver ada di `core/DriverManager.java`:
  - Mengatur system property `webdriver.gecko.driver` ke `Driver/geckodriver.exe`
  - Membuka URL dasar `https://higo.id/`
  - Implicit wait 2 detik, window maximize
- `BaseTest` menyiapkan dan mematikan driver sebelum/sesudah setiap metode test.
- Test dieksekusi melalui TestNG suite di `src/test/java/runner/testng.xml` (sudah direferensikan oleh Gradle task `test`).

## Menjalankan
1. Buka terminal di root proyek.
2. Jalankan perintah Gradle berikut:
   - Windows (PowerShell/CMD):
     ```bash
     .\gradlew.bat test
     ```
   - Atau (jika Gradle Wrapper dieksekusi via sh):
     ```bash
     ./gradlew test
     ```
3. Hasil laporan:
   - HTML report: `build/reports/tests/test/index.html`

## Menjalankan Test Tertentu
- Menjalankan satu metode test menggunakan filter Gradle:
  ```bash
  ./gradlew test --tests "tests.HomePageTest.wifiAdvertisingTest"
  ```
- Menjalankan satu kelas:
  ```bash
  ./gradlew test --tests "tests.HomePageTest"
  ```
- Atau atur `testng.xml` untuk mengatur test suite/metode yang ingin dijalankan.

## Page Objects Utama
- `HomePage`: aksi scroll, navigasi ke layanan (WiFi Advertising, HIGOspot, Integrated Digital Agency).
- `WifiAdvertisingPage`, `HigoSpotPage`, `IntegratedDigitalAgencyPage`: navigasi lanjutan ke form kontak.
- `ContactUsPage`: pengisian form (nama, email, telepon, perusahaan, layanan, pesan) dan verifikasi tombol Submit.

## Tips & Troubleshooting
- Jika Firefox tidak terbuka atau driver gagal inisialisasi:
  - Pastikan versi Firefox kompatibel dengan GeckoDriver.
  - Pastikan `Driver/geckodriver.exe` dapat dieksekusi dan sesuai arsitektur (x64).
- Jika situs lambat dimuat, pertimbangkan untuk menambah waktu tunggu eksplisit di Page Object yang relevan.
- Jika ingin memakai browser lain, tambahkan driver dan logika inisialisasi baru di `DriverManager`.

## Perintah Berguna
- Bersihkan hasil build:
  ```bash
  ./gradlew clean
  ```
- Build + test (default `test` sudah menjalankan suite TestNG):
  ```bash
  ./gradlew test
  ```

## Lisensi
Penggunaan untuk tujuan pembelajaran/pengujian. Silakan sesuaikan sesuai kebutuhan internal Anda.
