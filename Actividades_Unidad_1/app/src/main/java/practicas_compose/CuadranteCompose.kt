package com.example.actividades_unidad_1.practicas_compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.actividades_unidad_1.ui.theme.Actividades_Unidad_1Theme

@Composable
fun CuadrantePantalla() {
    // La columna principal que divide la pantalla en 2 filas (arriba y abajo)
    Column(Modifier.fillMaxWidth()) {
        // Fila Superior
        Row(Modifier.weight(1f)) {
            CuadroInformacion(
                titulo = "Text composable",
                descripcion = "Displays text and follows the recommended Jetpack Compose design guidelines.",
                colorFondo = Color(0xFFEADDFF),
                modifier = Modifier.weight(1f)
            )
            CuadroInformacion(
                titulo = "Image composable",
                descripcion = "Creates a composable that lays out and draws a given Painter class object.",
                colorFondo = Color(0xFFD0BCFF),
                modifier = Modifier.weight(1f)
            )
        }
        // Fila Inferior
        Row(Modifier.weight(1f)) {
            CuadroInformacion(
                titulo = "Row composable",
                descripcion = "A layout composable that places its children in a horizontal sequence.",
                colorFondo = Color(0xFFB69DF8),
                modifier = Modifier.weight(1f)
            )
            CuadroInformacion(
                titulo = "Column composable",
                descripcion = "A layout composable that places its children in a vertical sequence.",
                colorFondo = Color(0xFFF6EDFF),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

// Función reutilizable para crear cada uno de los 4 cuadros
@Composable
private fun CuadroInformacion(
    titulo: String,
    descripcion: String,
    colorFondo: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorFondo)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = titulo,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Text(
            text = descripcion,
            textAlign = TextAlign.Justify
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CuadrantePreview() {
    Actividades_Unidad_1Theme {
        CuadrantePantalla()
    }
}