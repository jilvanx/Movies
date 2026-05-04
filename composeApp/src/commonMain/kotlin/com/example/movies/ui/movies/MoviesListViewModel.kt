package com.example.movies.ui.movies

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movies.data.repository.MoviesRepository
import com.example.movies.domain.model.MovieSection
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MoviesListViewModel(
    private val moviesRepository: MoviesRepository
) : ViewModel() {

    private val _moviesListState = MutableStateFlow<MoviesListState>(MoviesListState.Loading)
    val moviesListState = _moviesListState.asStateFlow()

    init {
        getMovieSection()
    }

    private fun getMovieSection() {
        viewModelScope.launch {
            try {
                val movieSections = moviesRepository.getMovieSection()
                _moviesListState.value = MoviesListState.Success(movieSections)
            } catch (e: Exception) {
                _moviesListState.value = MoviesListState.Error(e.message ?: "Unknown error")
            }
        }

    }

    sealed interface MoviesListState {
        data object Loading : MoviesListState
        data class Success(val moviesSection: List<MovieSection>) : MoviesListState
        data class Error(val message: String) : MoviesListState
    }

}