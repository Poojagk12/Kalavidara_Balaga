package com.example.kalavidarabalaga.ui.navigation

import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.kalavidarabalaga.ui.screens.ArtistDetailScreen
import com.example.kalavidarabalaga.ui.screens.FavoritesScreen
import com.example.kalavidarabalaga.ui.screens.MainScreen
import com.example.kalavidarabalaga.ui.viewmodel.ArtistViewModel

@Composable
fun KalavidaraNavGraph(
    navController: NavHostController,
    viewModel: ArtistViewModel = viewModel()
) {
    val artists by viewModel.artists.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val isSortedByDistrict by viewModel.isSortedByDistrict.collectAsState()
    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = Screen.Main.route
    ) {
        composable(Screen.Main.route) {
            MainScreen(
                artists = artists,
                searchQuery = searchQuery,
                isSortedByDistrict = isSortedByDistrict,
                onSearchQueryChange = { viewModel.onSearchQueryChange(it) },
                onSortToggle = { viewModel.toggleSortByDistrict() },
                navController = navController,
                onArtistClick = { artistId ->
                    navController.navigate(Screen.Detail.createRoute(artistId))
                },
                onFavoriteToggle = { id -> viewModel.toggleFavorite(id) },
                onMapClick = { artist ->
                    val uri = "geo:${artist.latitude},${artist.longitude}?q=${Uri.encode(artist.name + ", " + artist.district)}"
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uri))
                    context.startActivity(intent)
                }
            )
        }
        
        composable(Screen.Favorites.route) {
            FavoritesScreen(
                favoriteArtists = artists.filter { it.isFavorite },
                navController = navController,
                onArtistClick = { artistId ->
                    navController.navigate(Screen.Detail.createRoute(artistId))
                },
                onFavoriteToggle = { id -> viewModel.toggleFavorite(id) },
                onMapClick = { artist ->
                    val uri = "geo:${artist.latitude},${artist.longitude}?q=${Uri.encode(artist.name + ", " + artist.district)}"
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uri))
                    context.startActivity(intent)
                }
            )
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("artistId") { type = NavType.IntType })
        ) { backStackEntry ->
            val artistId = backStackEntry.arguments?.getInt("artistId")
            val artist = artists.find { it.id == artistId }
            artist?.let {
                ArtistDetailScreen(
                    artist = it,
                    onBack = { navController.popBackStack() },
                    onFavoriteToggle = { viewModel.toggleFavorite(it.id) },
                    onMapClick = {
                        val uri = "geo:${it.latitude},${it.longitude}?q=${Uri.encode(it.name + ", " + it.district)}"
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uri))
                        context.startActivity(intent)
                    },
                    onAddReview = { review ->
                        viewModel.addReview(it.id, review)
                    }
                )
            }
        }
    }
}
