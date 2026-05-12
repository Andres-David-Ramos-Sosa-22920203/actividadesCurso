package com.example.bookshelf.model

// model/Book.kt
data class BookSearchResponse(
    val items: List<BookItem>?
)

data class BookItem(
    val id: String,
    val volumeInfo: VolumeInfo?
)

data class VolumeInfo(
    val title: String?,
    val imageLinks: ImageLinks?
)

// model/Book.kt
data class ImageLinks(
    val thumbnail: String?
) {
    val httpsThumbnail: String?
        get() = thumbnail?.replace("http://", "https://")
}