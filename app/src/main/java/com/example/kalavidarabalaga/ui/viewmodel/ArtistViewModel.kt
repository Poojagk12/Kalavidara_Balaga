package com.example.kalavidarabalaga.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kalavidarabalaga.data.ArtistRepository
import com.example.kalavidarabalaga.model.Artist
import com.example.kalavidarabalaga.model.Review
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

class ArtistViewModel : ViewModel() {
    private val _allArtists = MutableStateFlow<List<Artist>>(ArtistRepository.getArtists())
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _isSortedByDistrict = MutableStateFlow(false)
    val isSortedByDistrict: StateFlow<Boolean> = _isSortedByDistrict.asStateFlow()

    val artists: StateFlow<List<Artist>> = combine(_allArtists, _searchQuery, _isSortedByDistrict) { artists, query, sortByDistrict ->
        val filtered = if (query.isEmpty()) {
            artists
        } else {
            artists.filter { 
                it.name.contains(query, ignoreCase = true) || 
                it.artForm.contains(query, ignoreCase = true) ||
                it.district.contains(query, ignoreCase = true)
            }
        }
        
        if (sortByDistrict) {
            filtered.sortedBy { it.district }
        } else {
            filtered
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ArtistRepository.getArtists()
    )

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun toggleSortByDistrict() {
        _isSortedByDistrict.update { !it }
    }

    fun toggleFavorite(artistId: Int) {
        _allArtists.update { currentList ->
            currentList.map { artist ->
                if (artist.id == artistId) artist.copy(isFavorite = !artist.isFavorite) else artist
            }
        }
    }

    fun addReview(artistId: Int, review: Review) {
        _allArtists.update { currentList ->
            currentList.map { artist ->
                if (artist.id == artistId) {
                    artist.copy(reviews = artist.reviews + review)
                } else artist
            }
        }
    }
}
