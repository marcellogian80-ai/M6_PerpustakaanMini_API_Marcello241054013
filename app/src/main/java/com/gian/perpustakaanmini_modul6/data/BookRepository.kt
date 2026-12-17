package com.gian.perpustakaanmini_modul6.data

import com.gian.perpustakaanmini_modul6.data.local.BookDao
import com.gian.perpustakaanmini_modul6.data.local.BookEntity
import com.gian.perpustakaanmini_modul6.data.local.toBookEntity
import com.gian.perpustakaanmini_modul6.model.Book
import kotlinx.coroutines.flow.Flow

/** Repository menyembunyikan akses DAO dari ViewModel dan UI. */
class BookRepository(private val dao: BookDao) {

    // Mengembalikan BookEntity (data mentah) agar ViewModel bisa memfilter isFavorite
    val books: Flow<List<BookEntity>> = dao.observeAll()

    suspend fun saveBook(book: Book) {
        val old = dao.findById(book.id)
        if (old == null) {
            dao.insert(book.toBookEntity())
        } else {
            dao.update(old.copy(
                title = book.title,
                author = book.author,
                category = book.category,
                stock = book.stock
            ))
        }
    }

    suspend fun delete(bookId: String) {
        dao.findById(bookId)?.let { dao.delete(it) }
    }

    suspend fun toggleFavorite(bookId: String) {
        dao.findById(bookId)?.let {
            dao.update(it.copy(isFavorite = !it.isFavorite))
        }
    }

    /** Data contoh hanya dimasukkan setelah tombol ditekan, bukan otomatis. */
    suspend fun seedDemoBooks() {
        if (dao.countBooks() != 0) return
        val demo = listOf(
            Book("B001", "Pemrograman Kotlin", "Dewi Pratama", "Pemrograman", 5),
            Book("B002", "Dasar Basis Data", "Bima Nugraha", "Basis Data", 3),
            Book("B003", "Algoritma dan Struktur Data", "Alya Putri", "Algoritma", 4),
            Book("B004", "Pengembangan Aplikasi Android", "Raka Wibowo", "Mobile", 2),
            Book("B005", "Pengantar Jaringan Komputer", "Sinta Permata", "Jaringan", 0),
            Book("B006", "Rekayasa Perangkat Lunak", "Fajar Aditya", "RPL", 7)
        )
        dao.insertAll(demo.map { it.toBookEntity() })
    }
}
