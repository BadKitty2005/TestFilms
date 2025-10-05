package com.example.testfilms.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testfilms.data.Film
import com.example.testfilms.data.FilmRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// класс для хранения состояния экрана списка фильмов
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
            val result = try {
                repo.FetchFilms()
            }
            catch (e: Exception) {
                Result.failure(e)
            }

            if (result.isSuccess) {
                val films = result.getOrThrow()
                    .sortedBy { it.localizedName?.lowercase() ?: "" }

                val genres = films
                    .flatMap { it.genres ?: emptyList() }
                    .distinct()
                    .sorted()

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    films = films,
                    displayedFilms = films,
                    genres = genres
                )
            }
            else {
                val exception = result.exceptionOrNull()
                val message = when (exception) {
                    is java.net.UnknownHostException -> "Ошибка подключения к сети"
                    is java.net.SocketTimeoutException -> "Превышено время ожидания ответа"
                    else -> "Не удалось загрузить данные"
                }

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = message
                )
            }
        }
    }
    // функция для обработки килка на жанр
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