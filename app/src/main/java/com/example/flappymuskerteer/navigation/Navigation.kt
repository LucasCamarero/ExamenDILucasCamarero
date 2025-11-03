package com.example.flappymuskerteer.navigation

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.flappymuskerteer.screen.AboutScreen
import com.example.flappymuskerteer.screen.GameScreen
import com.example.flappymuskerteer.screen.SettingsScreen
import com.example.flappymuskerteer.viewmodel.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    var navController = rememberNavController()
    val context: Context = LocalContext.current
    val gameViewModel: GameViewModel = viewModel()

    Scaffold(
        // barra superior
        topBar = { TopBar(context) },

        // barra inferior
        bottomBar = { BottomBar(navController) }

        // cuerpo central
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .background(Color.Black),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // definición de rutas de pantallas
            NavHost(
                navController = navController,
                startDestination = "home"
            ) {
                composable("home") {
                    GameScreen(gameViewModel)
                }
                composable("about") {
                    AboutScreen()
                }
                composable("settings") {
                    SettingsScreen(gameViewModel)
                }
            }
        }
    }
}

// Crea la barra superior
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(context: Context) {
    TopAppBar(
        colors = topAppBarColors(
            containerColor = Color.Black,
            titleContentColor = Color.White,
        ),
        title = {
            Text(
                "Flappy Simple",
                fontSize = 30.sp,
            )
        },
        actions = {
            // Intent: enlace a Github
            IconButton(onClick = {
                val url = "https://github.com/LucasCamarero?tab=repositories"
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                context.startActivity(intent)
            }) {
                Icon(
                    Icons.Default.AccountCircle,
                    contentDescription = "GitHub",
                    tint = Color.White,
                    modifier = Modifier.size(30.dp)
                )
            }

            // Intent: enviar email
            IconButton(onClick = {
                val recipient = "l.camareroperez@ikasle.eus"
                val subject = "Prueba desde jet compose"
                val body = "Esto es una prueba del examen de DI"
                val uri = ("mailto:$recipient"
                        + "?subject=${Uri.encode(subject)}"
                        + "&body=${Uri.encode(body)}").toUri()
                val intent = Intent(Intent.ACTION_SENDTO).apply { data = uri }
                context.startActivity(intent)
            }) {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Email",
                    tint = Color.White,
                    modifier = Modifier.size(30.dp)
                )
            }

            // Intent: compartir mensaje en whatssapp
            IconButton(onClick = {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, "Examen de DI")
                }
                context.startActivity(Intent.createChooser(intent, "Compartir con"))

            }) {
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = "Compartir",
                    tint = Color.White,
                    modifier = Modifier.size(30.dp)
                )
            }
        }
    )
}

// Crea la barra inferior
@Composable
fun BottomBar(navController: NavHostController) {

    NavigationBar(containerColor = Color.DarkGray) {

        // Home
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            selected = navController.currentBackStackEntry?.destination?.route == "home",
            onClick = {
                navController.navigate("home") {
                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            label = {
                Text(
                    "Home",
                    fontSize = 10.sp,
                    textAlign = TextAlign.Center
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.White,
                selectedTextColor = Color.White,
                unselectedIconColor = Color.White,
                unselectedTextColor = Color.White,
                indicatorColor = Color.Transparent
            )
        )

        // About
        NavigationBarItem(
            icon = { Icon(Icons.Default.Info, contentDescription = "about") },
            selected = navController.currentBackStackEntry?.destination?.route == "about",
            onClick = {
                navController.navigate("about") {
                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            label = {
                Text(
                    "About",
                    fontSize = 10.sp,
                    textAlign = TextAlign.Center
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.White,
                selectedTextColor = Color.White,
                unselectedIconColor = Color.White,
                unselectedTextColor = Color.White,
                indicatorColor = Color.Transparent
            )
        )

        // Settings
        NavigationBarItem(
            icon = { Icon(Icons.Default.Build, contentDescription = "settings") },
            selected = navController.currentBackStackEntry?.destination?.route == "settings",
            onClick = {
                navController.navigate("settings") {
                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            label = {
                Text(
                    "Settings",
                    fontSize = 10.sp,
                    textAlign = TextAlign.Center
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.White,
                selectedTextColor = Color.White,
                unselectedIconColor = Color.White,
                unselectedTextColor = Color.White,
                indicatorColor = Color.Transparent
            )
        )
    }
}