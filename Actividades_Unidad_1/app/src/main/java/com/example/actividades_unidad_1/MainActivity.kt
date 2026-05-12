package com.example.actividades_unidad_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.actividades_unidad_1.ui.theme.Actividades_Unidad_1Theme

// --- IMPORTS DE TODAS LAS ACTIVIDADES DE LA UNIDAD 1 ---
import com.example.actividades_unidad_1.Tarjeta_de_felicitación.Greeting
import com.example.actividades_unidad_1.Happy_Birthday.GreetingImage
import com.example.actividades_unidad_1.practicas_compose.ArticuloPantalla
import com.example.actividades_unidad_1.practicas_compose.AdministradorTareasPantalla
import com.example.actividades_unidad_1.practicas_compose.CuadrantePantalla
import com.example.actividades_unidad_1.practicas_compose.TarjetaPresentacionPantalla

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Actividades_Unidad_1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    // 1. Tarjeta de Saludo Inicial
                    // Greeting(name = "Andrés")

                    // 2. Tarjeta de Cumpleaños con Imagen (Codelab 2)
                    // GreetingImage(message = "Happy Birthday Sam!", from = "From Emma")

                    // 3. Artículo de Jetpack Compose (Problema de práctica 1)
                    // ArticuloPantalla()

                    // 4. Administrador de Tareas (Problema de práctica 2)
                    // AdministradorTareasPantalla()

                    // 5. Cuadrante de Compose (Problema de práctica 3)
                    // CuadrantePantalla()

                    // 6. TRABAJO FINAL: Tarjeta de Presentación
                    TarjetaPresentacionPantalla()

                }
            }
        }
    }
}