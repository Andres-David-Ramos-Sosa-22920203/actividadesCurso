package com.example.mycity.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
// Importamos los datos con el nombre exacto que pusimos en CityData.kt
import com.example.mycity.ui.data.MyCityCategory
import com.example.mycity.ui.data.LocalDataProvider
import com.example.mycity.ui.data.Recommendation

data class CityUiState(
    val categories: List<MyCityCategory> = MyCityCategory.values().toList(),
    val currentCategory: MyCityCategory = MyCityCategory.Restaurants,
    val currentRecommendation: Recommendation? = null,
    val recommendations: List<Recommendation> = emptyList()
)

class CityViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CityUiState())
    val uiState: StateFlow<CityUiState> = _uiState.asStateFlow()

    init {
        updateCategory(MyCityCategory.Restaurants)
    }

    fun updateCategory(category: MyCityCategory) {
        val filtered = LocalDataProvider.allRecommendations.filter {
            it.category == category
        }
        _uiState.update { currentState ->
            currentState.copy(
                currentCategory = category,
                recommendations = filtered
            )
        }
    }

    fun updateRecommendation(recommendation: Recommendation) {
        _uiState.update { currentState ->
            currentState.copy(currentRecommendation = recommendation)
        }
    }
}