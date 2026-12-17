package com.gian.perpustakaanmini_modul6.model
/** Data API hanya untuk dibaca; berbeda dari data Room yang bisa di-CRUD. */
data class OnlineBook(
    val workId: String,
    val title: String,
    val author: String,
    val publishYear: Int?,
    val coverId: Long?
) {
    val coverUrl: String?
        get() = coverId?.let { "https://covers.openlibrary.org/b/id/$it-M.jpg" }
}
