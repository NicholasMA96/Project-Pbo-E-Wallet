# Project PBO - Sistem E-Wallet Sederhana

**Nama :** Nicholas Manuel Abraham
**Kampus :** Universitas Esa Unggul
**Nim :** 20250801011
**Mata kuliah :** Pemrograman Berorientasi Objek (PBO)

Project dikerjakan bertahap: setiap pertemuan menambah code sesuai materi minggu itu.
Setiap folder `Pertemuan-N` berisi project **lengkap** pada tahap tersebut dan bisa langsung di-compile sendiri.

| Folder | Materi | Tambahan di project |
|--------|--------|---------------------|
| Pertemuan-1 | Ide project | Deskripsi sistem dan daftar variabel |
| Pertemuan-2 | Tipe data, variabel, method, ekspresi | Variabel akun, method info akun dan hitung saldo |
| Pertemuan-3 | Control statement | Menu `switch`, validasi `if-else` |
| Pertemuan-4 | Function dan parameter | Fungsi void dan fungsi returning value |
| Pertemuan-5 | Encapsulation | Class `Akun` (private, getter, setter) |
| Pertemuan-6 | Constructor, loop, inheritance | Constructor `Akun`, menu `do-while`, `AkunPremium extends Akun` |
| Pertemuan-7 | Memory management | Calling sequence, call frames (simple dan reference variables), `static` |
| Pertemuan-8 | Inheritance | `Pembayaran` dengan child `PembayaranLunas` dan `PembayaranCicilan` |
| Pertemuan-9 | Inheritance (lanjutan) | Sama dengan Pertemuan-8 |
| Pertemuan-10 | Polymorphism | Array `Pembayaran[]` untuk riwayat, fungsi dipisah ke `LayananEWallet` |
| Pertemuan-11 | Exception handling | `try-catch-finally`, `throw`/`throws`, custom exception (nested class) `SaldoTidakCukupException` dan `NominalTidakValidException` |

## Cara menjalankan

Masuk ke salah satu folder pertemuan, lalu:

```bash
javac *.java
java Project_pbo
```
