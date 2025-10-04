package com.example.spotify

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowCircleDown
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.spotify.ui.theme.*

data class Song(val title: String, val artist: String, val imageUrl: String)
data class Playlist(val name: String, val description: String, val saves: String, val duration: String, val imageUrl: String, val songs: List<Song>)

val samplePlaylist = Playlist(
    name = "Today's Top Hits",
    description = "The hottest 50 songs. Cover: Sabrina Carpenter",
    saves = "35,212,210 saves",
    duration = "2h 50m",
    imageUrl = "https://picsum.photos/seed/spotify/300/300",
    songs = listOf(
        Song("Busy Woman", "Sabrina Carpenter", "https://picsum.photos/seed/a/100/100"),
        Song("Die With A Smile", "Lady Gaga, Bruno Mars", "https://picsum.photos/seed/b/100/100"),
        Song("I Can Do It With a Broken Heart", "Taylor Swift", "https://picsum.photos/seed/c/100/100"),
        Song("Espresso", "Sabrina Carpenter", "https://picsum.photos/seed/d/100/100"),
        Song("Good Luck, Babe!", "Chappell Roan", "https://picsum.photos/seed/e/100/100"),
        Song("Love Me JeJe", "Tems", "https://picsum.photos/seed/f/100/100"),
        Song("A Bar Song (Tipsy)", "Shaboozey", "https://picsum.photos/seed/g/100/100"),
        Song("Not Like Us", "Kendrick Lamar", "https://picsum.photos/seed/h/100/100"),
        Song("BIRDS OF A FEATHER", "Billie Eilish", "https://picsum.photos/seed/i/100/100"),
        Song("Gata Only", "FloyyMenor, Cris Mj", "https://picsum.photos/seed/j/100/100")
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SPOTIFYTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = { SpotifyBottomAppBar() }
                ) { innerPadding ->
                    PlaylistScreen(
                        playlist = samplePlaylist,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PlaylistScreen(playlist: Playlist, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.fillMaxSize().background(SpotifyBlack)) {
        item {
            PlaylistHeader(playlist = playlist)
        }
        items(playlist.songs) { song ->
            SongListItem(song = song)
        }
    }
}

@Composable
fun PlaylistHeader(playlist: Playlist) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(all = 16.dp),
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(playlist.imageUrl)
                .crossfade(true)
                .build(),
            contentDescription = "Playlist Cover",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(200.dp)
                .align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = playlist.name,
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            color = SpotifyWhite
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = playlist.description,
            style = MaterialTheme.typography.bodySmall,
            color = SpotifyLightGray,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "${playlist.saves} • ${playlist.duration}",
            style = MaterialTheme.typography.bodySmall,
            color = SpotifyLightGray,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.ArrowCircleDown,
                contentDescription = "Download",
                tint = SpotifyLightGray
            )
            Spacer(modifier = Modifier.width(24.dp))
            Icon(
                imageVector = Icons.Filled.PersonAdd,
                contentDescription = "Add to playlist",
                tint = SpotifyLightGray
            )
            Spacer(modifier = Modifier.width(24.dp))
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "More options",
                tint = SpotifyLightGray
            )
            Spacer(modifier = Modifier.weight(1f))
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(SpotifyGreen)
                    .clickable { }
            ) {
                Icon(
                    imageVector = Icons.Filled.PlayArrow,
                    contentDescription = "Play",
                    tint = SpotifyBlack,
                    modifier = Modifier.size(36.dp)
                )
            }
        }
    }
}

@Composable
fun SongListItem(song: Song) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(song.imageUrl)
                .crossfade(true)
                .build(),
            contentDescription = "Song Thumbnail",
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(48.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(text = song.title, color = SpotifyWhite)
            Text(text = song.artist, color = SpotifyLightGray)
        }
        Spacer(modifier = Modifier.weight(1f))
        Icon(
            imageVector = Icons.Default.MoreVert,
            contentDescription = "More options",
            tint = SpotifyLightGray
        )
    }
}

@Composable
fun SpotifyBottomAppBar() {
    BottomAppBar(
        containerColor = SpotifyBlack
    ) {
        NavigationBarItem(
            selected = true,
            onClick = { /*TODO*/ },
            icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
            label = { Text("Home") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = SpotifyWhite,
                unselectedIconColor = SpotifyLightGray,
                selectedTextColor = SpotifyWhite,
                unselectedTextColor = SpotifyLightGray,
                indicatorColor = SpotifyDarkGray
            )
        )
        NavigationBarItem(
            selected = false,
            onClick = { /*TODO*/ },
            icon = { Icon(Icons.Filled.Search, contentDescription = "Search") },
            label = { Text("Search") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = SpotifyWhite,
                unselectedIconColor = SpotifyLightGray,
                selectedTextColor = SpotifyWhite,
                unselectedTextColor = SpotifyLightGray,
                indicatorColor = SpotifyDarkGray
            )
        )
        NavigationBarItem(
            selected = false,
            onClick = { /*TODO*/ },
            icon = { Icon(Icons.Filled.List, contentDescription = "Your Library") },
            label = { Text("Your Library") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = SpotifyWhite,
                unselectedIconColor = SpotifyLightGray,
                selectedTextColor = SpotifyWhite,
                unselectedTextColor = SpotifyLightGray,
                indicatorColor = SpotifyDarkGray
            )
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF121212)
@Composable
fun PlaylistScreenPreview() {
    SPOTIFYTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = { SpotifyBottomAppBar() }
        ) { innerPadding ->
            PlaylistScreen(
                playlist = samplePlaylist,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
