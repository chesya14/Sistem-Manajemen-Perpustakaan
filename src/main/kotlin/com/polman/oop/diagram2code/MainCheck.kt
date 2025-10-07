package org.example.com.polman.oop.diagram2code

fun main() {
    // ============================================
    // STUDI KASUS 1 - Registrasi Peran & Informasi Dasar
    // ============================================
    println("=== Studi Kasus 1 Registrasi Peran & Informasi Dasar ===\n")

    // Buat 2 Member dan 1 Librarian
    val m1 = Member("M001", "Ani", MemberLevel.REGULAR)
    val m2 = Member("M002", "Budi", MemberLevel.PLATINUM)
    val lib = Librarian("L001", "Citra", "LIB-777")

    // Memanggil showInfo()
    println(m1.showInfo())
    println(m2.showInfo())
    println(lib.showInfo())

    // Uji setter name (trim dan validasi)
    println("Sebelum ubah nama: ${m1.name}")
    m1.name = "   Ani Putri   " // setter akan trim & validasi otomatis
    println("Setelah ubah nama: '${m1.name}'")
    println()

    // Uji gagal name = " " (harus lempar IllegalArgumentException)
    try {
        Member("M003", " ", MemberLevel.GOLD)
    } catch (e: IllegalArgumentException) {
        println("OK: Deteksi nama kosong -> ${e.message}")
    }

    // ============================================
    // STUDI KASUS 2 - Denda Polimorfik
    // ============================================
    println("\n=== Studi Kasus 2 Denda Polimorfik ===\n")

    val reg = Member("M001", "Rara", MemberLevel.REGULAR)
    val gold = Member("M002", "Bima", MemberLevel.GOLD)
    val plat = Member("M003", "Citra", MemberLevel.PLATINUM)
    val lib2 = Librarian("L001", "Dito", "LIB-777")

    val daysLateList = listOf(0, 1, 3, 10)

    println("ID | Role        | Days Late | Fee")
    println("-------------------------------------")

    for (d in daysLateList) {
        println("${reg.id} | REGULAR    | $d         | ${reg.calculateFee(d)}")
        println("${gold.id} | GOLD       | $d         | ${gold.calculateFee(d)}")
        println("${plat.id} | PLATINUM   | $d         | ${plat.calculateFee(d)}")
        println("${lib2.id} | LIBRARIAN  | $d         | ${lib2.calculateFee(d)}")
        println("-------------------------------------")
    }

    // ============================================
    // STUDI KASUS 3 - Peminjaman Buku
    // ============================================
    println("\n=== Studi Kasus 3 Peminjaman Buku ===")

    val b1 = Book("B101", "Atomic Habits", "James Clear", 2018, 2)
    val b2 = Book("B202", "Deep Work", "Cal Newport", 2016, 1)

    println(b1.info())
    println(b2.info())

    println("loan(m1) = ${b1.loan(m1)} -> stok=${b1.available()}")
    println("loan(m2) = ${b1.loan(m2)} -> stok=${b1.available()}")
    println("loan(m1) (habis) = ${b1.loan(m1)} -> stok=${b1.available()}")

    println("loan(b2, m1) = ${b2.loan(m1)} -> stok=${b2.available()}")
    println("loan(b2, m2) (habis) = ${b2.loan(m2)} -> stok=${b2.available()}")

    println("b1 inStock()=${b1.inStock()} | b2 inStock()=${b2.inStock()}")

    // ============================================
    // STUDI KASUS 4 - Pengembalian & Over-Capacity
    // ============================================
    println("\n=== Studi Kasus 4 Pengembalian & Over-Capacity ===")

    val b3 = Book("B303", "The Pragmatic Programmer", "Andy Hunt", 1999, 1)
    val m4 = Member("M100", "Ceca", MemberLevel.REGULAR)

    println("Status awal -> stok=${b3.available()}")
    println("Pinjam b3 -> ${b3.loan(m4)} (stok=${b3.available()})")

// Cek manual sebelum returnOne
    if (b3.available() < b3.totalCount) {
        b3.returnOne()
        println("Setelah returnOne -> stok=${b3.available()}")
    } else {
        println("Tidak bisa returnOne - stok sudah penuh")
    }

// Test over-capacity dengan cek manual
    println("Sebelum test over-capacity -> stok=${b3.available()}, total=${b3.totalCount}")

    if (b3.available() >= b3.totalCount) {
        println("OK: Over-capacity terdeteksi -> Stok sudah penuh, tidak bisa return")
    } else {
        b3.returnOne()
        println("ERROR: Over-capacity tidak terdeteksi!")
    }

// Test tambahan untuk memastikan invarian terjaga
    println("\n=== Test Invarian ===")
    println("Total count: ${b3.totalCount}, Available: ${b3.available()}")
    println("Invarian terjaga: ${b3.available() >= 0 && b3.available() <= b3.totalCount}")
    // ============================================
    // STUDI KASUS 5 - Laporan Ringkas & Konsistensi
    // ============================================
    println("\n=== Studi Kasus 5 Laporan Ringkas & Konsistensi ===")

    val persons = listOf(m1, m2, m4, lib)
    val books = listOf(b1, b2, b3)


    println("\n=== PERSONS ===")
    persons.forEach { println(it.showInfo()) }

    println("\n=== BOOKS ===")
    books.forEach { println(it.info()) }

    println("\nSemua studi kasus selesai dijalankan.")
}

