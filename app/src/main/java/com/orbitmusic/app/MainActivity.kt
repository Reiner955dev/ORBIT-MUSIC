package com.orbitmusic.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF090D18)
private val Panel = Color(0xFF151C2D)
private val Mint = Color(0xFF65E6C2)
private val Muted = Color(0xFF9AA6BA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { OrbitMusicApp() }
    }
}

@Composable
fun OrbitMusicApp() {
    var tab by remember { mutableStateOf("Inicio") }
    var query by remember { mutableStateOf("") }
    var playing by remember { mutableStateOf(false) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Night, surface = Panel, primary = Mint,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(
            containerColor = Night,
            bottomBar = {
                NavigationBar(containerColor = Panel, contentColor = Muted) {
                    listOf("Inicio", "Buscar", "Biblioteca").forEach { item ->
                        NavigationBarItem(
                            selected = tab == item,
                            onClick = { tab = item },
                            icon = {
                                Icon(
                                    when (item) {
                                        "Buscar" -> Icons.Default.Search
                                        "Biblioteca" -> Icons.Default.LibraryMusic
                                        else -> Icons.Default.Home
                                    }, contentDescription = item
                                )
                            },
                            label = { Text(item) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Mint,
                                selectedTextColor = Mint,
                                indicatorColor = Color(0xFF263B46),
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                Modifier.fillMaxSize().padding(padding)
                    .background(Brush.verticalGradient(listOf(Color(0xFF17283A), Night)))
                    .padding(horizontal = 20.dp)
            ) {
                Spacer(Modifier.height(22.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.GraphicEq, null, tint = Mint, modifier = Modifier.size(30.dp))
                    Spacer(Modifier.width(9.dp))
                    Text("ORBIT", fontSize = 23.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                    Text(" MUSIC", fontSize = 23.sp, fontWeight = FontWeight.Light, color = Mint, letterSpacing = 1.sp)
                }
                Spacer(Modifier.height(28.dp))
                when (tab) {
                    "Buscar" -> {
                        Text("Descubre tu música", fontSize = 26.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(16.dp))
                        OutlinedTextField(
                            value = query, onValueChange = { query = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("Buscar canciones o artistas…", color = Muted) },
                            leadingIcon = { Icon(Icons.Default.Search, null) },
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp)
                        )
                        Spacer(Modifier.height(18.dp))
                        Text("La búsqueda de archivos y catálogos se añadirá en la siguiente etapa.", color = Muted)
                    }
                    "Biblioteca" -> {
                        Text("Tu biblioteca", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(12.dp))
                        EmptyLibrary()
                    }
                    else -> {
                        Text("Tu espacio. Tu música.", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                        Text("Todo empieza con lo que te gusta.", color = Muted)
                        Spacer(Modifier.height(24.dp))
                        Box(
                            Modifier.fillMaxWidth().height(174.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                Modifier.fillMaxSize().background(
                                    Brush.linearGradient(listOf(Color(0xFF235B60), Color(0xFF252B52))),
                                    RoundedCornerShape(24.dp)
                                ).padding(20.dp),
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("ORBIT PICKS", color = Mint, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                                Column {
                                    Text("Tu próxima\nbanda sonora", fontSize = 25.sp, fontWeight = FontWeight.Bold)
                                    Text("Una experiencia hecha para escuchar.", color = Color(0xFFD4E5E8))
                                }
                            }
                        }
                        Spacer(Modifier.height(25.dp))
                        Text("Escucha a tu manera", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(12.dp))
                        EmptyLibrary()
                    }
                }
                Spacer(Modifier.weight(1f))
                Row(
                    Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.size(42.dp).background(Color(0xFF263B46), RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.MusicNote, null, tint = Mint)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Nada reproduciéndose", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                        Text("Elige audio de tu dispositivo", color = Muted, fontSize = 11.sp)
                    }
                    IconButton(onClick = { playing = !playing }, enabled = false) {
                        Icon(if (playing) Icons.Default.Pause else Icons.Default.PlayArrow, null, tint = Mint)
                    }
                }
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun EmptyLibrary() {
    Column(
        Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Default.LibraryMusic, null, tint = Mint, modifier = Modifier.size(34.dp))
        Spacer(Modifier.height(8.dp))
        Text("Tu colección te espera", fontWeight = FontWeight.Bold)
        Text("Aquí aparecerán tus canciones y listas.", color = Muted, fontSize = 12.sp)
    }
}
