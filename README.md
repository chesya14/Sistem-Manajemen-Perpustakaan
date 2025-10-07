# Sistem Manajemen Perpustakaan (OOP Kotlin Project)


## Penjelasan proyek
Proyek ini adalah penerapan Object-Oriented Programming (OOP) dengan bahasa Kotlin.
Sistem dibuat untuk menggambarkan cara kerja dasar sebuah perpustakaan.

Fitur utama:
- Membuat dan mengecek data Member (anggota) dengan level keanggotaan: REGULAR, GOLD, PLATINUM.

- Membuat Librarian (petugas perpustakaan) dengan kode staf.

- Mengelola Book (buku) termasuk peminjaman dan pengembalian.

- Menggunakan interface Loanable untuk aturan peminjaman.

- Dilengkapi pengujian otomatis dengan JUnit 5

---

## Struktur Kelas
```
org.example.com.polman.opp.diagram2code
│
├── Person.kt           ← Abstract class untuk Member & Librarian
├── Member.kt           ← Turunan Person dengan atribut level (enum)
├── Librarian.kt        ← Turunan Person dengan atribut staffCode
├── MemberLevel.kt      ← Enum: REGULAR, GOLD, PLATINUM
├── Book.kt             ← Kelas buku, implementasi dari Loanable
├── Loanable.kt         ← Interface dengan fungsi loan()
├── maincheck.kt        ← File eksekusi utama studi kasus
└── test/
    ├── PersonCreationTest.kt
    ├── FeePolicyPolymorphismTest.kt
    ├── BookCreationTest.kt
    └── BookLoanAndReturnTest.kt
```

---

## Cara Menjalankan
```
Melalui IntelliJ IDEA:

1. Buka proyek di IntelliJ

2. Jalankan file maincheck.kt

3. Lihat hasil di console.
```
## Contoh Output Akhir
```
=== Studi Kasus 1 Registrasi Peran & Informasi Dasar ===

Member ID: M001, Name: Ani, Level: REGULAR
Member ID: M002, Name: Budi, Level: PLATINUM
Librarian ID: L001, Name: Citra, Staff Code: LIB-777
Sebelum ubah nama: Ani
Setelah ubah nama: 'Ani Putri'

OK: Deteksi nama kosong -> Nama tidak boleh kosong

=== Studi Kasus 2 Denda Polimorfik ===

ID | Role        | Days Late | Fee
-------------------------------------
M001 | REGULAR    | 0         | 0.0
M002 | GOLD       | 0         | 0.0
M003 | PLATINUM   | 0         | 0.0
L001 | LIBRARIAN  | 0         | 0.0
-------------------------------------
M001 | REGULAR    | 1         | 2000.0
M002 | GOLD       | 1         | 1500.0
M003 | PLATINUM   | 1         | 1000.0
L001 | LIBRARIAN  | 1         | 0.0
-------------------------------------
M001 | REGULAR    | 3         | 2000.0
M002 | GOLD       | 3         | 1500.0
M003 | PLATINUM   | 3         | 1000.0
L001 | LIBRARIAN  | 3         | 0.0
-------------------------------------
M001 | REGULAR    | 10         | 2000.0
M002 | GOLD       | 10         | 1500.0
M003 | PLATINUM   | 10         | 1000.0
L001 | LIBRARIAN  | 10         | 0.0
-------------------------------------

=== Studi Kasus 3 Peminjaman Buku ===
Book ID: B101 | Title: Atomic Habits | Author: James Clear | Year: 2018 | Stock: 2/2
Book ID: B202 | Title: Deep Work | Author: Cal Newport | Year: 2016 | Stock: 1/1
loan(m1) = true -> stok=1
loan(m2) = true -> stok=0
loan(m1) (habis) = false -> stok=0
loan(b2, m1) = true -> stok=0
loan(b2, m2) (habis) = false -> stok=0
b1 inStock()=false | b2 inStock()=false

=== Studi Kasus 4 Pengembalian & Over-Capacity ===
Status awal -> stok=1
Pinjam b3 -> true (stok=0)
Setelah returnOne -> stok=1
Sebelum test over-capacity -> stok=1, total=1
OK: Over-capacity terdeteksi -> Stok sudah penuh, tidak bisa return

=== Test Invarian ===
Total count: 1, Available: 1
Invarian terjaga: true

=== Studi Kasus 5 Laporan Ringkas & Konsistensi ===

=== PERSONS ===
Member ID: M001, Name: Ani Putri, Level: REGULAR
Member ID: M002, Name: Budi, Level: PLATINUM
Member ID: M100, Name: Ceca, Level: REGULAR
Librarian ID: L001, Name: Citra, Staff Code: LIB-777

=== BOOKS ===
Book ID: B101 | Title: Atomic Habits | Author: James Clear | Year: 2018 | Stock: 0/2
Book ID: B202 | Title: Deep Work | Author: Cal Newport | Year: 2016 | Stock: 0/1
Book ID: B303 | Title: The Pragmatic Programmer | Author: Andy Hunt | Year: 1999 | Stock: 1/1
```

---

## Identitas

**Nama:** Chesya Kinanti - 224443004

**Mata Kuliah:** Object Oriented Programming (OOP)  

**Bahasa:** Kotlin  

**Testing:** JUnit5 + Gradle

---
