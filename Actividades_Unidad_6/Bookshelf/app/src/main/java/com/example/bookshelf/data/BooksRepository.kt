package com.example.bookshelf.data

import com.example.bookshelf.model.BookItem
import com.example.bookshelf.network.BooksApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlinx.coroutines.delay

// 1. LA INTERFAZ (El contrato)
interface BooksRepository {
    suspend fun getBooks(query: String): List<BookItem>
}

// 2. LA IMPLEMENTACIÓN (Aquí va la lógica de los libros)
class NetworkBooksRepository(
    private val booksApiService: BooksApiService
) : BooksRepository {
    override suspend fun getBooks(query: String): List<BookItem> {
        val response = booksApiService.getBooks(query)
        // Tomamos solo 10 para no saturar la API de Google y evitar el error 429
        val items = response.items?.take(10) ?: return emptyList()

        return items.map { item ->
            delay(600) // Pausa de seguridad para que Google no nos bloquee
            booksApiService.getBook(item.id)
        }
    }
}

// 3. EL CONTENEDOR (Solo configura Retrofit)
interface AppContainer {
    val booksRepository: BooksRepository
}

class DefaultAppContainer : AppContainer {
    private val baseUrl = "https://www.googleapis.com/books/v1/"

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create())
        .baseUrl(baseUrl)
        .build()

    private val retrofitService: BooksApiService by lazy {
        retrofit.create(BooksApiService::class.java)
    }

    override val booksRepository: BooksRepository by lazy {
        NetworkBooksRepository(retrofitService)
    }
}