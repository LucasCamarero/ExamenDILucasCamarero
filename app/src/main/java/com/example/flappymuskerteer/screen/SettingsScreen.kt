package com.example.flappymuskerteer.screen

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import com.example.flappymuskerteer.viewmodel.GameViewModel
import com.example.flappymuskerteer.R

@Composable
fun SettingsScreen(gameViewModel: GameViewModel) {

    val coloresPajaro = listOf(Color.Red, Color.Blue, Color.Yellow)

    val coloresTuberias = listOf(Color.Green, Color.DarkGray, Color.Cyan)

    val coloresFondo = listOf(Color.Cyan, Color.LightGray, Color.White)

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            // Se recoge la imagen elegida de la galeria
            gameViewModel.selectBackgroundImageUri(uri)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // Pájaros
        Text("Pájaro", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(8.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            coloresPajaro.forEach { color ->
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(color)
                        .clickable {
                            gameViewModel.setColorPajaro(color)
                        }
                )
            }
            // Imagen del pájaro de twitter
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.White)
                    .clickable {
                        gameViewModel.setImagenPajaro(R.drawable.bird)
                    }
            ) {
                Image(
                    painter = painterResource(id = R.drawable.bird),
                    contentDescription = "pajaro_twitter",
                    alignment = Alignment.Center
                )
            }
        }

        // Tuberías
        Text("Tubería", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(8.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            coloresTuberias.forEach { color ->
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(color)
                        .clickable {
                            gameViewModel.setColorTuberias(color)
                        }
                )
            }
        }

        // Fondos
        Text("Fondo", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(8.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            coloresFondo.forEach { color ->
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(color)
                        .clickable {
                            gameViewModel.setcolorFondo(color)
                        }
                )
            }
            // Imagen del atardecer
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.Black)
                    .clickable {
                        gameViewModel.selectBackgroundImageRes(R.drawable.background)
                    }
            ) {
                Image(
                    painter = painterResource(id = R.drawable.background),
                    contentDescription = "pajaro_twitter",
                    alignment = Alignment.Center
                )
            }
            // Imagen de la galería
            IconButton(onClick = {
                launcher.launch("image/*")
            }) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Añadir_imagen",
                    tint = Color.Magenta,
                    modifier = Modifier.size(30.dp)
                )
            }
        }
    }
}


