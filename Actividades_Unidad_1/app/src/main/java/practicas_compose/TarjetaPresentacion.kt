package com.example.actividades_unidad_1.practicas_compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.actividades_unidad_1.R
import com.example.actividades_unidad_1.ui.theme.Actividades_Unidad_1Theme

@Composable
fun TarjetaPresentacionPantalla() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFD2E8D4)), // Color verde claro de fondo
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceAround
    ) {
        // PARTE SUPERIOR: Logo, Nombre y Título
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val image = painterResource(R.drawable.android_logo)
            Box(
                modifier = Modifier
                    .height(120.dp)
                    .width(120.dp)
                    .background(Color(0xFF073042)) // Fondo oscuro para el logo
            ) {
                Image(
                    painter = image,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize()
                )
            }
            Text(
                text = "Andrés Ramos Sosa",
                fontSize = 40.sp,
                fontWeight = FontWeight.Light,
                modifier = Modifier.padding(top = 10.dp)
            )
            Text(
                text = "Estudiante de Ing. en TICs",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF006D3B) // Color verde oscuro
            )
        }

        // PARTE INFERIOR: Información de contacto
        Column(
            modifier = Modifier.padding(bottom = 30.dp)
        ) {
            ContactoItem(icon = "📞", info = "+52 951 123 4567")
            ContactoItem(icon = "🌐", info = "@AndresDev")
            ContactoItem(icon = "✉️", info = "andres.ramos@itvo.edu.mx")
        }
    }
}

// Función actualizada para recibir un Emoji (String)
@Composable
fun ContactoItem(icon: String, info: String) {
    Row(
        modifier = Modifier.padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = icon,
            fontSize = 24.sp
        )
        Text(
            text = info,
            modifier = Modifier.padding(start = 20.dp),
            fontSize = 16.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TarjetaPreview() {
    Actividades_Unidad_1Theme {
        TarjetaPresentacionPantalla()
    }
}