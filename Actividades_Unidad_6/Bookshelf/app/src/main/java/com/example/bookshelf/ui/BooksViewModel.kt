package com.example.bookshelf.ui

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.bookshelf.data.BooksApplication
import com.example.bookshelf.data.BooksRepository
import com.example.bookshelf.model.BookItem
import com.example.bookshelf.model.ImageLinks
import com.example.bookshelf.model.VolumeInfo
import kotlinx.coroutines.launch

// Definición de los estados de la pantalla
sealed interface BooksUiState {
    data class Success(val books: List<BookItem>) : BooksUiState
    object Error : BooksUiState
    object Loading : BooksUiState
}

class BooksViewModel(private val booksRepository: BooksRepository) : ViewModel() {

    // Estado que observa la UI
    var booksUiState: BooksUiState by mutableStateOf(BooksUiState.Loading)
        private set

    // Se ejecuta en cuanto se crea el ViewModel
    init {
        getBooks()
    }

    fun getBooks(query: String = "jazz history") {
        viewModelScope.launch {
            booksUiState = BooksUiState.Loading

            val baseImageUrl = "https://picsum.photos/200/300"

            val librosFalsos = listOf(
                BookItem("1", VolumeInfo(
                    title = "Programación Android en el ITVO",
                    imageLinks = ImageLinks("$baseImageUrl?random=1") // Imagen aleatoria 1
                )),
                BookItem("2", VolumeInfo(
                    title = "Kotlin para el futuro Ingeniero",
                    imageLinks = ImageLinks("$baseImageUrl?random=2") // Imagen aleatoria 2
                )),
                BookItem("3", VolumeInfo(
                    title = "Arquitectura de Software Limpia",
                    imageLinks = ImageLinks("$baseImageUrl?random=3") // Imagen aleatoria 3
                )),
                BookItem("4", VolumeInfo(
                    title = "El arte de programar en Compose",
                    imageLinks = ImageLinks("$baseImageUrl?random=4") // Imagen aleatoria 4
                )),
                BookItem("5", VolumeInfo(
                    title = "Base de Datos y Retrofit",
                    imageLinks = ImageLinks("$baseImageUrl?random=5") // Imagen aleatoria 5
                ))
            )

            booksUiState = BooksUiState.Success(librosFalsos)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                // El casting ahora es explícito a tu carpeta data
                val application = (this[APPLICATION_KEY] as com.example.bookshelf.data.BooksApplication)
                val booksRepository = application.container.booksRepository
                BooksViewModel(booksRepository = booksRepository)
            }
        }
    }
}