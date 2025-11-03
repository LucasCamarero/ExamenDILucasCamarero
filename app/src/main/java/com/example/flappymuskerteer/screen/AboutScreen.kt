package com.example.flappymuskerteer.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flappymuskerteer.R

data class MiniJuego(val titulo: String, val descripcion: String, val imageResId: Int)

@Composable
fun AboutScreen() {
    val miniJuegos = listOf(
        MiniJuego(
            "Juego de Memoria",
            "Recuerda las cartas y encuentra pares.",
            R.drawable.juegomemoria
        ),
        MiniJuego("3 en Raya", "Consigue 3 en raya antes que el rival.", R.drawable.juegoenraya),
        MiniJuego("Adivina el Número", "Adivina el número secreto.", R.drawable.juegoadivinanumero),
        MiniJuego(
            "Pulsa rápido",
            "Pulsa el botón tantas veces como puedas en 10 segundos.",
            R.drawable.juegopulsarapido
        ),
    )

    LazyColumn {
        // Card de presentación
        item {
            Presentacion()
        }

        // Cards de los juegos
        for (juego in miniJuegos) {
            item {
                MiniGameTarjeta(juego)
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}


@Composable
fun Presentacion() {
    // tarjeta de presentación
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
            .background(Color.White),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // imagen android
        Image(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = "android",
            modifier = Modifier
                .size(130.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // texto presentación 1
        Text(
            "Desarrollador Android especializado en juegos",
            fontSize = 14.sp,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(25.dp))

        // línea
        Divider(
            color = Color.Black,
            thickness = 1.dp,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(15.dp))

        // texto presentación 2
        Text(
            "Lucas Camarero",
            fontSize = 14.sp,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(15.dp))
    }
}


@Composable
fun MiniGameTarjeta(minijuego: MiniJuego) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Gray)
    ) {
        Column (
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ){
            // imagen juego
            Image(
                painter = painterResource(id = minijuego.imageResId),
                contentDescription = "imagen juego",
                modifier = Modifier
                    .size(250.dp)
                    .padding(15.dp),
            )

            Spacer(modifier = Modifier.height(5.dp))

            // título
            Text(
                minijuego.titulo,
                fontSize = 25.sp,
                color = Color.White,
                textAlign = TextAlign.Left
            )

            Spacer(modifier = Modifier.height(16.dp))

            // descripción
            Text(
                minijuego.descripcion,
                fontSize = 18.sp,
                color = Color.White,
                textAlign = TextAlign.Left
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

    }
}





