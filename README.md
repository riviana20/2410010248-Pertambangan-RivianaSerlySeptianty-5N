# Aplikasi Pertambangan (CRUD Java Swing + MySQL)

Aplikasi desktop berbasis **Java Swing (NetBeans)** untuk mengelola data operasional pertambangan: **Check List Unit**, **Hauling**, dan **Trouble Unit**. Data disimpan di database MySQL `pertambangan_2410010248` dan diakses lewat JDBC.

Dibuat sebagai tugas mata kuliah Pemrograman Berorientasi Objek (PBO).

## Fitur

- **Frame utama** sebagai menu navigasi ke tiga modul.
- **CRUD lengkap** di setiap modul: Simpan, Cari, Ubah, Hapus, dan Bersih.
- **Cari data langsung di tabel**: ketik di kolom "cari data" untuk menyaring data berdasarkan teks yang terkandung di dalamnya (query `LIKE`).
- **Validasi input**: ID wajib diisi, semua kolom wajib terisi, dan pengecekan **duplikat ID** saat simpan (data lama ditampilkan ke text field).
- **Tabel data** (`JTable`) yang menampilkan seluruh isi tabel; klik baris untuk mengisi text field.
- **Validasi format waktu** pada modul Hauling (`yyyy-MM-dd HH:mm:ss`).
- Operasi CRUD di `crud.java` memakai `PreparedStatement` agar aman dari SQL injection. Pencarian "cari data" masih memakai `Statement` biasa.

## Struktur Project

```
.
├── Pertambangan/                     # Project NetBeans
│   ├── src/
│   │   ├── konfigdb/
│   │   │   └── crud.java             # Koneksi database & operasi CRUD
│   │   ├── frame/
│   │   │   ├── frameutama.java       # Menu utama
│   │   │   ├── framechecklistunit.java
│   │   │   ├── framehauling.java
│   │   │   └── frametroubleunit.java
│   │   └── pertambangan/
│   │       └── Pertambangan.java     # Class main
│   ├── nbproject/                    # Konfigurasi NetBeans
│   ├── build.xml
│   └── manifest.mf
├── pertambangan_2410010248.sql       # Skrip database
└── README.md
```

## Struktur Database

Nama database: `pertambangan_2410010248`

| Tabel | Kolom |
|---|---|
| `check_list_unit` | `id`, `list_unit` |
| `hauling` | `id`, `loading`, `dumping`, `lokasi_loading`, `lokasi_hauling`, `waktu` (datetime) |
| `trouble_unit` | `id`, `keterangan_unit` |

Skrip lengkap (struktur tabel dan data contoh) tersedia di file [`pertambangan_2410010248.sql`](pertambangan_2410010248.sql).

## Teknologi

- Java (Swing / AWT)
- NetBeans IDE
- MySQL (XAMPP / phpMyAdmin)
- MySQL Connector/J (`mysql-connector-java-5.1.23-bin.jar`)

## Cara Menjalankan

1. **Clone repository**
   ```bash
   git clone https://github.com/riviana20/2410010248-Pertambangan-RivianaSerlySeptianty-5N.git
   ```
2. **Jalankan MySQL** (misalnya lewat XAMPP), buka phpMyAdmin, lalu klik tab **Import** dan pilih file `pertambangan_2410010248.sql`. Database, tabel, dan data contoh akan terbuat otomatis.
3. **Buka project** `Pertambangan` di NetBeans (`File > Open Project`).
4. **Tambahkan library MySQL Connector/J**: klik kanan `Libraries > Add JAR/Folder`, lalu pilih file `mysql-connector-java-5.1.23-bin.jar`. Path JAR bawaan project mengarah ke komputer pembuat, jadi perlu diganti.
5. **Cek konfigurasi koneksi** di `src/konfigdb/crud.java`:
   ```java
   private String username = "root";
   private String password = "";
   private String jdbcurl = "jdbc:mysql://localhost:3306/pertambangan_2410010248";
   ```
6. **Run** project (`F6`). Class utama: `pertambangan.Pertambangan`.

## Cara Penggunaan

| Tombol | Fungsi |
|---|---|
| **Simpan** | Menambah data baru. Jika ID sudah ada, muncul pesan duplikat dan data lama ditampilkan. |
| **Cari** | Mencari data berdasarkan ID lalu menampilkannya di text field. |
| **Kolom cari data** | Menyaring isi tabel saat diketik. Pada Hauling, kolom waktu tidak ikut dicari. |
| **Ubah** | Mengubah data yang dipilih dari tabel/hasil pencarian. |
| **Hapus** | Menghapus data yang dipilih. |
| **Bersih** | Mengosongkan seluruh text field. |
| **Tutup** | Menutup frame yang sedang dibuka. |

Format waktu pada modul **Hauling**: `yyyy-MM-dd HH:mm:ss` (contoh: `2026-12-05 08:30:00`).

## Tampilan

<img width="1600" height="900" alt="menuutama" src="https://github.com/user-attachments/assets/a7972897-5aa3-479f-bf6d-9b52ed5b256d" />

<img width="1600" height="900" alt="cheklist" src="https://github.com/user-attachments/assets/4d2c1b55-b60e-4649-9bee-87da4297274e" />

<img width="1600" height="900" alt="hauling" src="https://github.com/user-attachments/assets/c7f9877a-3ecb-4e0e-831f-b6a39bf2695f" />

<img width="1600" height="900" alt="trouble" src="https://github.com/user-attachments/assets/6c0f66b7-cb8c-405f-8af2-5d884fd2db15" />

## Penulis

**Riviana Serly Septianty**
NPM: 2410010248
Teknik Informatika, Universitas Islam Kalimantan Muhammad Arsyad Al Banjari (Uniska MAB) Banjarmasin
