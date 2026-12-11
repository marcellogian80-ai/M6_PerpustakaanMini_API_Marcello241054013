package com.gian.perpustakaanmini_modul5.viewmodel

import com.gian.perpustakaanmini_modul5.model.Book

data class LibraryUiState(
    val books: List<Book> = emptyList(),
    val searchQuery: String = "",
    val favoriteIds: Set<String> = emptySet(),
    val isLoading: Boolean = true // <-- Tambahan baru
) {
    val visibleBooks: List<Book>
        get() = books.filter { book ->
            val matchesSearch = book.title.contains(searchQuery, ignoreCase = true) ||
                    book.author.contains(searchQuery, ignoreCase = true)
            val onlyAvailable = false
            val matchesStock = !onlyAvailable || book.stock > 0 // (Filter stok dari Modul 4)
            matchesSearch && matchesStock
        }

    val favoriteBooks: List<Book>
        get() = books.filter { it.id in favoriteIds }
}
