package id.uii.pab.perpustakaanmini.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.uii.pab.perpustakaanmini.data.BookRepository
import id.uii.pab.perpustakaanmini.model.Book
import kotlinx.coroutines.launch

// TODO T3: Ubah header kelas di bawah ini menjadi:
//   class BookViewModel(
//       private val repository: BookRepository = BookRepository()
//   ) : ViewModel() {
class BookViewModel(
    private val repository: BookRepository = BookRepository()
) : ViewModel() {

    var isLoading by mutableStateOf(false)
        private set

    var books by mutableStateOf<List<Book>>(emptyList())
        private set

    // TODO T2: Lengkapi fungsi ini.
    //  1. Ubah isLoading menjadi true.
    //  2. Jalankan viewModelScope.launch { }.
    //  3. Di dalam launch: panggil getBooks(), simpan hasilnya ke books,
    //     lalu ubah isLoading menjadi false.
    // TODO T3: Ganti getBooks() dengan repository.getBooks().
    fun loadBooks() {
        isLoading = true
        viewModelScope.launch {
            books = repository.getBooks()
            isLoading = false
        }
    }

    // TODO T2: Kembalikan book dari books yang id-nya sama dengan parameter id.
    //  Jika tidak ada, kembalikan null. Petunjuk: gunakan firstOrNull { }.
    fun getBookById(id: Int): Book? {
        return books.firstOrNull { it.id == id }
    }
}
