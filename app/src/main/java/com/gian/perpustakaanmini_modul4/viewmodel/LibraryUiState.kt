package com.gian.perpustakaanmini_modul4.viewmodel

import com.gian.perpustakaanmini_modul4.model.Book

data class LibraryUiState(
    val books: List<Book> = emptyList(),
    val searchQuery: String = "",
    val favoriteIds: Set<String> = emptySet(),
    val onlyAvailable: Boolean = false // <-- Properti baru
) {
    val visibleBooks: List<Book>
        get() = books.filter { book ->
            val matchesSearch = book.title.contains(searchQuery, ignoreCase = true) ||
                    book.author.contains(searchQuery, ignoreCase = true)
            val matchesStock = !onlyAvailable || book.stock > 0 // <-- Filter stok
            matchesSearch && matchesStock
        }

    val favoriteBooks: List<Book>
        get() = books.filter { it.id in favoriteIds }
}
