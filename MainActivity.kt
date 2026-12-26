package com.larv.music

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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

private val Ink = Color(0xFF101010)
private val Panel = Color(0xFF242424)
private val Violet = Color(0xFFE2E2E2)
private val Muted = Color(0xFFA6A6A6)

data class Track(val title: String, val artist: String, val duration: String)

private val demoTracks = listOf(
    Track("Midnight City", "M83", "4:03"),
    Track("Sunset Lover", "Petit Biscuit", "3:57"),
    Track("The Less I Know The Better", "Tame Impala", "3:36"),
    Track("After Dark", "Mr.Kitty", "4:17"),
    Track("Intro", "The xx", "2:07")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LarvApp() }
    }
}

@Composable
fun LarvApp() {
    var tab by remember { mutableStateOf("Inicio") }
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf(demoTracks.first()) }
    var playing by remember { mutableStateOf(false) }
    val favorites = remember { mutableStateListOf<Track>() }
    val playlists = remember { mutableStateListOf("Mis favoritos", "Para escuchar después") }
    var showPlaylistDialog by remember { mutableStateOf(false) }
    var playlistName by remember { mutableStateOf("") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Ink, surface = Panel, primary = Violet,
            onBackground = Color.White, onSurface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Ink,
            bottomBar = {
                Column {
                    MiniPlayer(selected, playing, onPlay = { playing = !playing })
                    NavigationBar(containerColor = Color(0xFF191919)) {
                        val tabs = listOf(
                            "Inicio" to Icons.Default.Home,
                            "Buscar" to Icons.Default.Search,
                            "Biblioteca" to Icons.Default.LibraryMusic,
                            "Artistas" to Icons.Default.Person
                        )
                        tabs.forEach { (label, icon) ->
                            NavigationBarItem(
                                selected = tab == label,
                                onClick = { tab = label },
                                icon = { Icon(icon, contentDescription = label) },
                                label = { Text(label, fontSize = 10.sp) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Violet,
                                    selectedTextColor = Violet,
                                    indicatorColor = Color(0xFF383838),
                                    unselectedIconColor = Muted,
                                    unselectedTextColor = Muted
                                )
                            )
                        }
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding)
                    .padding(horizontal = 20.dp)
            ) {
                when (tab) {
                    "Inicio" -> HomeScreen(
                        onPlay = { selected = it; playing = true },
                        onFavorites = { track ->
                            if (favorites.contains(track)) favorites.remove(track) else favorites.add(track)
                        },
                        favorites = favorites,
                        onCreatePlaylist = { showPlaylistDialog = true },
                        playlists = playlists
                    )
                    "Buscar" -> SearchScreen(
                        query = query,
                        onQuery = { query = it },
                        onPlay = { selected = it; playing = true }
                    )
                    "Biblioteca" -> LibraryScreen(
                        favorites = favorites,
                        playlists = playlists,
                        onPlay = { selected = it; playing = true },
                        onCreatePlaylist = { showPlaylistDialog = true }
                    )
                    else -> ArtistsScreen()
                }
            }
        }

        if (showPlaylistDialog) {
            AlertDialog(
                onDismissRequest = { showPlaylistDialog = false },
                title = { Text("Nueva playlist") },
                text = {
                    OutlinedTextField(
                        value = playlistName,
                        onValueChange = { playlistName = it },
                        label = { Text("Nombre de la playlist") },
                        singleLine = true
                    )
                },
                confirmButton = {
                    TextButton(onClick = {
                        if (playlistName.isNotBlank()) playlists.add(playlistName.trim())
                        playlistName = ""
                        showPlaylistDialog = false
                    }) { Text("Crear") }
                },
                dismissButton = {
                    TextButton(onClick = { showPlaylistDialog = false }) { Text("Cancelar") }
                },
                containerColor = Panel
            )
        }
    }
}

@Composable
fun HomeScreen(
    onPlay: (Track) -> Unit,
    onFavorites: (Track) -> Unit,
    favorites: List<Track>,
    onCreatePlaylist: () -> Unit,
    playlists: List<String>
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 22.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("LARV", fontSize = 30.sp, fontWeight = FontWeight.Black, color = Color.White)
                Text(".", fontSize = 34.sp, fontWeight = FontWeight.Black, color = Violet)
                Spacer(Modifier.weight(1f))
                Icon(Icons.Default.AccountCircle, null, tint = Muted, modifier = Modifier.size(30.dp))
            }
            Spacer(Modifier.height(20.dp))
            Text("Tu música. Tu espacio.", fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Text("Vuelve a escuchar lo que te mueve.", color = Muted)
        }
        item {
            Box(
                Modifier.fillMaxWidth().height(164.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    Modifier.fillMaxSize().background(
                        Brush.linearGradient(listOf(Color(0xFF6545A5), Color(0xFF28213D), Color(0xFF191919))),
                        RoundedCornerShape(24.dp)
                    )
                )
                Column(Modifier.padding(20.dp)) {
                    Text("DESCUBRE TU SONIDO", color = Color(0xFFF0F0F0), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("Dale play\na tu mundo.", fontSize = 25.sp, fontWeight = FontWeight.Bold, lineHeight = 29.sp)
                }
                Icon(Icons.Default.GraphicEq, null, tint = Color(0x44777777), modifier = Modifier.align(Alignment.CenterEnd).padding(18.dp).size(76.dp))
            }
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Escuchado para ti", fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.weight(1f))
                Text("Ver todo", color = Violet, fontSize = 12.sp)
            }
        }
        items(demoTracks) { track ->
            TrackRow(
                track = track,
                isFavorite = favorites.contains(track),
                onPlay = { onPlay(track) },
                onFavorite = { onFavorites(track) }
            )
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Tus playlists", fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.weight(1f))
                IconButton(onClick = onCreatePlaylist) {
                    Icon(Icons.Default.Add, "Crear playlist", tint = Violet)
                }
            }
            playlists.forEach { name ->
                Row(
                    Modifier.fillMaxWidth().padding(vertical = 7.dp)
                        .background(Panel, RoundedCornerShape(14.dp)).padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.QueueMusic, null, tint = Violet)
                    Spacer(Modifier.width(12.dp))
                    Text(name, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
fun SearchScreen(query: String, onQuery: (String) -> Unit, onPlay: (Track) -> Unit) {
    Column(Modifier.fillMaxSize().padding(top = 26.dp)) {
        Text("Buscar", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Encuentra canciones y artistas.", color = Muted)
        Spacer(Modifier.height(18.dp))
        OutlinedTextField(
            value = query, onValueChange = onQuery,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("¿Qué quieres escuchar?") },
            leadingIcon = { Icon(Icons.Default.Search, null) },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Violet, unfocusedBorderColor = Color(0xFF666666)
            )
        )
        Spacer(Modifier.height(18.dp))
        val results = demoTracks.filter {
            it.title.contains(query, true) || it.artist.contains(query, true)
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(results) { TrackRow(it, false, { onPlay(it) }, {}) }
            if (results.isEmpty()) item { Text("No encontramos resultados.", color = Muted) }
        }
    }
}

@Composable
fun LibraryScreen(
    favorites: List<Track>,
    playlists: List<String>,
    onPlay: (Track) -> Unit,
    onCreatePlaylist: () -> Unit
) {
    Column(Modifier.fillMaxSize().padding(top = 26.dp)) {
        Text("Tu biblioteca", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Todo lo que guardas, en un solo lugar.", color = Muted)
        Spacer(Modifier.height(20.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Playlists", fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.weight(1f))
            TextButton(onClick = onCreatePlaylist) { Text("+ Crear", color = Violet) }
        }
        playlists.forEach { name ->
            Row(Modifier.fillMaxWidth().padding(vertical = 6.dp).background(Panel, RoundedCornerShape(14.dp)).padding(14.dp)) {
                Icon(Icons.Default.QueueMusic, null, tint = Violet)
                Spacer(Modifier.width(12.dp))
                Text(name)
            }
        }
        Spacer(Modifier.height(20.dp))
        Text("Canciones favoritas", fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        if (favorites.isEmpty()) {
            Text("Todavía no guardas canciones. Toca el corazón en una canción para añadirla aquí.", color = Muted)
        } else {
            LazyColumn { items(favorites) { TrackRow(it, true, { onPlay(it) }, {}) } }
        }
    }
}

@Composable
fun ArtistsScreen() {
    Column(Modifier.fillMaxSize().padding(top = 26.dp)) {
        Text("Artistas", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Explora perfiles y descubre más música.", color = Muted)
        Spacer(Modifier.height(20.dp))
        Box(
            Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(18.dp)
        ) {
            Column {
                Icon(Icons.Default.Person, null, tint = Violet, modifier = Modifier.size(38.dp))
                Spacer(Modifier.height(10.dp))
                Text("Perfiles de artistas", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("Esta sección se conectará a un catálogo autorizado en la siguiente etapa.", color = Muted)
            }
        }
    }
}

@Composable
fun TrackRow(
    track: Track,
    isFavorite: Boolean,
    onPlay: () -> Unit,
    onFavorite: () -> Unit
) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(48.dp).background(
                Brush.linearGradient(listOf(Color(0xFF777777), Color(0xFF292929))),
                RoundedCornerShape(12.dp)
            ),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.MusicNote, null, tint = Color.White)
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(track.title, fontWeight = FontWeight.SemiBold, maxLines = 1)
            Text(track.artist, color = Muted, fontSize = 12.sp)
        }
        IconButton(onClick = onFavorite) {
            Icon(
                if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                "Favorito", tint = if (isFavorite) Violet else Muted
            )
        }
        IconButton(onClick = onPlay) {
            Icon(Icons.Default.PlayArrow, "Reproducir", tint = Color.White)
        }
    }
}

@Composable
fun MiniPlayer(track: Track, playing: Boolean, onPlay: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().background(Color(0xFF292929)).padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(42.dp).background(
                Brush.linearGradient(listOf(Color(0xFF777777), Color(0xFF292929))),
                RoundedCornerShape(9.dp)
            ),
            contentAlignment = Alignment.Center
        ) { Icon(Icons.Default.MusicNote, null, tint = Color.White) }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(track.title, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, maxLines = 1)
            Text(track.artist, color = Muted, fontSize = 11.sp)
        }
        IconButton(onClick = onPlay) {
            Icon(if (playing) Icons.Default.Pause else Icons.Default.PlayArrow, "Reproducir o pausar", tint = Color.White)
        }
    }
}
