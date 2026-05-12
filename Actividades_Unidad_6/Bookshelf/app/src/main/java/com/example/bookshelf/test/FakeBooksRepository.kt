package com.example.bookshelf.test

import com.example.bookshelf.data.BooksRepository
import com.example.bookshelf.model.BookItem
import com.example.bookshelf.model.VolumeInfo

// test/FakeBooksRepository.kt
class FakeBooksRepository : BooksRepository {
    override suspend fun getBooks(query: String): List<BookItem> {
        return listOf(
            BookItem(id = "1", volumeInfo = VolumeInfo("Libro Prueba", null))
        )
    }
}