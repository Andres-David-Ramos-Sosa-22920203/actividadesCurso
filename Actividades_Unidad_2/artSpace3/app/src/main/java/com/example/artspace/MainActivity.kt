package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                ArtSpaceScreen()
            }
        }
    }
}

@Composable
fun ArtSpaceScreen() {
    var currentStep by remember { mutableStateOf(1) }

    val imageResource = when (currentStep) {
        1 -> R.drawable.artspace1
        2 -> R.drawable.artspace2
        3 -> R.drawable.artspace3
        else -> R.drawable.artspace4
    }

    val title = when (currentStep) {
        1 -> "Sailing Under the Bridge"
        2 -> "Family Reunion"
        3 -> "Mountain Peaks"
        else -> "Sailing Under the Bridge"
    }

    val author = when (currentStep) {
        1 -> "Kat Kuan (2017)"
        2 -> "Alberto Matus (2024)"
        3 -> "Unknown Artist (2020)"
        else -> "Kat Kuan (2017)"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Surface(
            modifier = Modifier
                .wrapContentSize()
                .padding(16.dp),
            shadowElevation = 8.dp,
            border = BorderStroke(2.dp, Color.LightGray)
        ) {
            Image(
                painter = painterResource(id = imageResource),
                contentDescription = title,
                modifier = Modifier.padding(32.dp),
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFECEEF4)
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Light
                )
                Text(
                    text = author,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Fila de Botones
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = {
                    if (currentStep > 1) currentStep--
                    else currentStep = 3
                },
                modifier = Modifier.width(130.dp)
            ) {
                Text("Previous")
            }

            Button(
                onClick = {
                    if (currentStep < 3) currentStep++
                    else currentStep = 1 
                },
                modifier = Modifier.width(130.dp)
            ) {
                Text("Next")
            }
        }
    }
}