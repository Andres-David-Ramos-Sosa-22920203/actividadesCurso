package com.example.mycity // Asegúrate de que este sea TU paquete

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.mycity.ui.CityApp // Importa tu CityApp
import com.example.mycity.ui.theme.MyCityTheme // O el nombre de tu tema

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Usa el tema de tu proyecto para que los colores se vean bien
            MyCityTheme {
                // Surface es el contenedor base que usa el color de fondo del tema
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // AQUÍ LLAMAS A TU APP
                    CityApp()
                }
            }
        }
    }
}