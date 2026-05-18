package com.example.kalavidarabalaga.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.kalavidarabalaga.model.Artist
import com.example.kalavidarabalaga.ui.components.ArtistList
import com.example.kalavidarabalaga.ui.components.KalavidaraSearchBar
import com.example.kalavidarabalaga.ui.components.KalavidaraTopBar
import com.example.kalavidarabalaga.ui.navigation.Screen

@Composable
fun MainScreen(
    artists: List<Artist>,
    searchQuery: String,
    isSortedByDistrict: Boolean,
    onSearchQueryChange: (String) -> Unit,
    onSortToggle: () -> Unit,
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
                    selected = true,
                    onClick = { /* Already here */ }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Favorites") },
                    label = { Text("Favorites") },
                    selected = false,
                    onClick = { 
                        navController.navigate(Screen.Favorites.route) {
                            popUpTo(Screen.Main.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            KalavidaraSearchBar(
                query = searchQuery,
                onQueryChange = onSearchQueryChange
            )
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilterChip(
                    selected = isSortedByDistrict,
                    onClick = onSortToggle,
                    label = { Text("Sort by District") },
                    leadingIcon = { Icon(Icons.AutoMirrored.Filled.Sort, contentDescription = null) }
                )
            }

            ArtistList(
                artists = artists,
                onArtistClick = onArtistClick,
                onFavoriteToggle = onFavoriteToggle,
                onMapClick = onMapClick
            )
        }
    }
}
