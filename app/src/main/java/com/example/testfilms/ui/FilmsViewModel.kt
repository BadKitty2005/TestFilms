package com.example.testfilms.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testfilms.data.Film
import com.example.testfilms.data.FilmRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class FilmsUiState(
    val isLoading: Boolean = false,
    val films: List<Film> = emptyList(),
    val displayedFilms: List<Film> = emptyList(),
    val genres: List<String> = emptyList(),
    val selectedGenre: String? = null,
    val error: String? = null
)

class FilmsViewModel(private val repo: FilmRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(FilmsUiState())
    val uiState: StateFlow<FilmsUiState> = _uiState

    init {
        loadFilms()
    }

    fun loadFilms() {
        _uiState.value = _uiState.value.copy(isLoading = true, error = null)
        viewModelScope.launch {
            val res = repo.FetchFilms()
            if (res.isSuccess) {
                val films = res.getOrThrow().sortedBy { it.localizedName?.lowercase() ?: "" }
                val genres = films.flatMap { it.genres ?: emptyList() }.distinct().sorted()
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    films = films,
                    displayedFilms = films,
                    genres = genres
                )
            } else {
                _uiState.value = _uiState.value.copy(isLoading = false, error = res.exceptionOrNull()?.message ?: "Unknown error")
            }
        }
    }

    fun onGenreClicked(genre: String) {
        val currentlySelected = _uiState.value.selectedGenre
        if (currentlySelected == genre) {
            _uiState.value = _uiState.value.copy(selectedGenre = null, displayedFilms = _uiState.value.films)
        } else {
            val filtered = _uiState.value.films.filter { film -> (film.genres ?: emptyList()).contains(genre) }
            _uiState.value = _uiState.value.copy(selectedGenre = genre, displayedFilms = filtered)
        }
    }
}