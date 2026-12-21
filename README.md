<img width="1917" height="1078" alt="Screenshot 2026-12-21 190003" src="https://github.com/user-attachments/assets/24969553-cf0b-4fdb-96f5-593f6512be27" /># Aplikasi Pertambangan (CRUD Java Swing + MySQL)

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

<img width="1920" height="1080" alt="Screenshot (1391)" src="https://github.com/user-attachments/assets/8e5d44e1-1aec-4c54-9969-a9432f08147b" />

<img width="1920" height="1080" alt="Screenshot (1392)" src="https://github.com/user-attachments/assets/85ac8a0d-03e6-477b-8f75-1125ad80335b" />

<img width="1920" height="1080" alt="Screenshot (1393)" src="https://github.com/user-attachments/assets/41d527f2-51d1-477f-920d-360622532ab2" />

<img width="1920" height="1080" alt="Screenshot (1395)" src="https://github.com/user-attachments/assets/3f7aff56-2e63-4599-a2b0-9d60338bdb86" />

<img width="1920" height="1080" alt="Screenshot (1398)" src="https://github.com/user-attachments/assets/94c41f0c-f9f9-4b01-bbe4-6c205eadc8a2" />

<img width="1917" height="1078" alt="Screenshot 2026-12-21 190003" src="https://github.com/user-attachments/assets/1d5eb7b4-2758-4b3b-9e23-224325fe2580" />

## Penulis

**Riviana Serly Septianty**
NPM: 2410010248
Teknik Informatika, Universitas Islam Kalimantan Muhammad Arsyad Al Banjari (Uniska MAB) Banjarmasin
