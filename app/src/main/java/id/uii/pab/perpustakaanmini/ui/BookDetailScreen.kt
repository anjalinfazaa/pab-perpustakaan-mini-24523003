package id.uii.pab.perpustakaanmini.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.uii.pab.perpustakaanmini.model.Book

/**
 * Layar detail satu book.
 *
 * @param book book yang dipilih, atau null jika tidak ditemukan
 * @param onBack dipanggil saat tombol kembali ditekan
 */
@Composable
fun BookDetailScreen(
    book: Book?,
    onBack: () -> Unit
) {
    // TODO T1: Buat Column (fillMaxSize, padding 16.dp) berisi:
    //  - tombol kembali: TextButton(onClick = onBack) { Text("←") }
    //  - jika book == null: Text("Buku tidak ditemukan")
    //  - jika tidak:
    //    - judul buku (gaya headlineSmall)
    //    - nama penulis
    //    - Text("Tahun terbit: ...") berisi book.year
    //    - Text("Sinopsis") dengan gaya titleMedium, lalu book.synopsis
    //  Semua teks harus diambil dari objek book, bukan diketik langsung.
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("←")
        }
        Spacer(modifier = Modifier.height(8.dp))
        if (book == null) {
            Text("Buku tidak ditemukan")
        } else {
            Text(
                text = book.title,
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = book.author,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Tahun terbit: ${book.year}",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Sinopsis",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = book.synopsis,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
