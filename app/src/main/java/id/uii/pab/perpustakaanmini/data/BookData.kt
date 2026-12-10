package id.uii.pab.perpustakaanmini.data

import id.uii.pab.perpustakaanmini.model.Book

// TODO T1: Isi daftar ini dengan minimal 5 book buatan Anda sendiri.
//  - Gunakan data class Book(id, title, author, year, synopsis).
//  - id unik, dimulai dari 1.
//  - year berisi tahun terbit, misalnya 2015.
//  - synopsis cukup satu kalimat.
//  Contoh format satu baris (jangan dipakai apa adanya):
//  Book(1, "Judul Buku", "Nama Penulis", 2015, "Sinopsis singkat buku."),
val dummyBooks: List<Book> = listOf(
    Book(1, "Hujan", "Tereliye", 2015, "Tentang hujan dan kenangannya."),
    Book(2, "Negeri 5 Menara", "A.Fuadi", 2014, "Tentang mimpi dan kehidupan pesantren"),
    Book(3, "Daun yang Jatuh Tak Pernah Membenci Angin", "Tereliye", 2016, "Novel yang mengingatkan pentingnya rasa syukur"),
    Book(4, "Negeri para Bedebah", "Tereliye", 2020, "Keboborokan sebuah negeri"),
    Book(5, "Ayah", "Andrea Hirata", 2018, "Novel tentang perjuangan seorang ayah"),
)
