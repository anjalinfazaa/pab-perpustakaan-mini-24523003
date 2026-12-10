package id.uii.pab.perpustakaanmini.data

import id.uii.pab.perpustakaanmini.model.Book
import kotlinx.coroutines.delay

class BookRepository {

    // TODO T3: Pindahkan fungsi getBooks() dari BookViewModel ke sini.
    //  - Fungsi tetap bertanda suspend dan tidak lagi private.
    //  - Isinya tetap: delay(1000L), lalu kembalikan dummyBooks.
    //  - Tekan Alt+Enter untuk menambahkan import yang kurang.
    suspend fun getBooks(): List<Book> {
        delay(1000L)
        return dummyBooks
    }
}
