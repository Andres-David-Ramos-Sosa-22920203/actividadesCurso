package com.example.mycity.ui.data

import androidx.annotation.DrawableRes

enum class MyCityCategory {
    CoffeeShops, Restaurants, Parks, Culture
}

data class Recommendation(
    val id: Int,
    val name: String,
    val description: String,
    val address: String,
    val category: MyCityCategory,
    @DrawableRes val imageRes: Int = 0
)

object LocalDataProvider {
    val allRecommendations = listOf(
        Recommendation(1, "Muss Café", "Café de especialidad en Oaxaca.", "Hidalgo 202", MyCityCategory.CoffeeShops),
        Recommendation(2, "Los Danzantes", "Comida típica gourmet.", "Alcalá 403", MyCityCategory.Restaurants),
        Recommendation(3, "El Llano", "Parque familiar.", "Pino Suárez", MyCityCategory.Parks),
        Recommendation(4, "Monte Albán", "Zona arqueológica.", "Carretera Monte Albán", MyCityCategory.Culture)
    )
}