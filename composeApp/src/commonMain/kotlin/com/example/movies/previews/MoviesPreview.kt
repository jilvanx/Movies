package com.example.movies.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.movies.domain.model.MovieSection
import com.example.movies.domain.model.movie1
import com.example.movies.ui.components.CastMemberItem
import com.example.movies.ui.components.MovieGenreChip
import com.example.movies.ui.components.MovieInfoItem
import com.example.movies.ui.components.MoviePoster
import com.example.movies.ui.moviedetail.MovieDetailViewModel
import com.example.movies.ui.moviedetail.MovieDetailsScreen
import com.example.movies.ui.movies.MoviesListScreen
import com.example.movies.ui.movies.MoviesListViewModel
import com.example.movies.ui.theme.MoviesAppTheme
import compose.icons.EvaIcons
import compose.icons.evaicons.Fill
import compose.icons.evaicons.fill.Star

@Preview(showBackground = true)
@Composable
private fun MoviePosterPreview() {
    MoviesAppTheme {
        MoviePoster(
            movie = movie1,
            onMoviePosterClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MoviesListScreenPreview() {
    MoviesAppTheme {
        MoviesListScreen(
            moviesListState = MoviesListViewModel.MoviesListState.Success(
                moviesSection = listOf(
                    MovieSection(
                        sectionType = MovieSection.SectionType.POPULAR,
                        movies = listOf(
                            movie1,
                        )
                    )
                )
            ),
            onMovieClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MovieDetailsScreenPreview() {
    MoviesAppTheme {
        MovieDetailsScreen(
            movieDetailState = MovieDetailViewModel.MovieDetailState.Success(
                movie1
            ),
            onNavigationIconClick = {}
        )
    }

}

@Preview(showBackground = true)
@Composable
private fun MovieInfoItemPreview() {
    MoviesAppTheme {
        MovieInfoItem(
            icon = EvaIcons.Fill.Star,
            text = "8.5"
        )
    }

}

@Preview(showBackground = true)
@Composable
private fun MovieGenreChipPreview() {
    MoviesAppTheme {
        MovieGenreChip(
            genre = "Action"
        )
    }

}

@Preview(showBackground = true)
@Composable
private fun CastMemberItem() {
    MoviesAppTheme {
        CastMemberItem(
            profilePictureUrl = "url",
            name = "Jilvan Silva",
            character = "Neo"
        )
    }

}

