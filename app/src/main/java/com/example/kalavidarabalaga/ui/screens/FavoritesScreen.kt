package com.example.kalavidarabalaga.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import com.example.kalavidarabalaga.model.Artist
import com.example.kalavidarabalaga.ui.components.ArtistList
import com.example.kalavidarabalaga.ui.components.KalavidaraTopBar
import com.example.kalavidarabalaga.ui.navigation.Screen

@Composable
fun FavoritesScreen(
    favoriteArtists: List<Artist>,
    navController: NavController,
    onArtistClick: (Int) -> Unit,
    onFavoriteToggle: (Int) -> Unit,
    onMapClick: (Artist) -> Unit
) {
    Scaffold(
        topBar = { KalavidaraTopBar() },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") },
                    selected = false,
                    onClick = { 
                        navController.navigate(Screen.Main.route) {
                            popUpTo(Screen.Main.route) { inclusive = true }
                        }
                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Favorites") },
                    label = { Text("Favorites") },
                    selected = true,
                    onClick = { /* Already here */ }
                )
            }
        }
    ) { innerPadding ->
        if (favoriteArtists.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "No Favorites Yet",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Your bookmarked artists will appear here.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            Column(modifier = Modifier.padding(innerPadding)) {
                ArtistList(
                    artists = favoriteArtists,
                    onArtistClick = onArtistClick,
                    onFavoriteToggle = onFavoriteToggle,
                    onMapClick = onMapClick
                )
            }
        }
    }
}
