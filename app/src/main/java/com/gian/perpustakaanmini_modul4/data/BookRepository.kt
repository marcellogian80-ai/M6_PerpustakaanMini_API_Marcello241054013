package com.gian.perpustakaanmini_modul4.data

import com.gian.perpustakaanmini_modul4.model.Book

/** Repository sementara: data masih berasal dari memori, belum menggunakan DB Room maupun API. */
class BookRepository {
    fun getAllBooks(): List<Book> = sampleBooks
}
