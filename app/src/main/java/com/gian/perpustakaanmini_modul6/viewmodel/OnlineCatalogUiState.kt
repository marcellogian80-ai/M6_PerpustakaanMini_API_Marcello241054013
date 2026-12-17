package com.gian.perpustakaanmini_modul6.viewmodel
import com.gian.perpustakaanmini_modul6.model.OnlineBook

data class OnlineCatalogUiState(
    val query: String = "android programming",
    val books: List<OnlineBook> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val hasSearched: Boolean = false
)
