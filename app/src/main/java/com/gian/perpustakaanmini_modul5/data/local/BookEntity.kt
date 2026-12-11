package com.gian.perpustakaanmini_modul5.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.gian.perpustakaanmini_modul5.model.Book

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey val id: String,
    val title: String,
    val author: String,
    val category: String,
    val stock: Int,
    val isFavorite: Boolean = false
)

fun BookEntity.toBook() = Book(id, title, author, category, stock)
fun Book.toBookEntity(isFavorite: Boolean = false) =
    BookEntity(id, title, author, category, stock, isFavorite)
