package com.example.movies.data.repository

import com.example.movies.data.mapper.toModel
import com.example.movies.data.network.KtorClient
import com.example.movies.domain.model.ImageSize
import com.example.movies.domain.model.Movie
import com.example.movies.domain.model.MovieSection
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.async
import kotlinx.coroutines.withContext

class MoviesRepository(
    private val ktorClient: KtorClient,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    suspend fun getMovieSection(): List<MovieSection> {
        return withContext(ioDispatcher) {
            val popularMoviesDeferred =
                async { ktorClient.getMovies(MovieSection.SectionType.POPULAR.value) }
            val topRatedMoviesDeferred =
                async { ktorClient.getMovies(MovieSection.SectionType.TOP_RATED.value) }
            val upcomingMoviesDeferred =
                async { ktorClient.getMovies(MovieSection.SectionType.UPCOMING.value) }


            val popularMovies = popularMoviesDeferred.await()
            val topRatedMovies = topRatedMoviesDeferred.await()
            val upcomingMovies = upcomingMoviesDeferred.await()

            listOf(
                MovieSection(
                    sectionType = MovieSection.SectionType.POPULAR,
                    movies = popularMovies.results.map { it.toModel() }
                ),

                MovieSection(
                    sectionType = MovieSection.SectionType.TOP_RATED,
                    movies = topRatedMovies.results.map { it.toModel() }
                ),

                MovieSection(
                    sectionType = MovieSection.SectionType.UPCOMING,
                    movies = upcomingMovies.results.map { it.toModel() }
                )
            )

        }
    }

    suspend fun getMovieDetails(movieId: Int): Result<Movie> {
        return withContext(ioDispatcher) {
            runCatching {
                val movieDetailsDeferred = async { ktorClient.getMovieDetails(movieId) }
                val creditsDeferred = async { ktorClient.getCredits(movieId) }
                val videosDeferred = async { ktorClient.getVideos(movieId) }

                val movieDetailsResponse = movieDetailsDeferred.await()
                val creditsResponse = creditsDeferred.await()
                val videosResponse = videosDeferred.await()

                val trailerYoutubeKey = videosResponse.results.firstOrNull { videoResponse ->
                    videoResponse.site.lowercase() == "youtube"
                            && videoResponse.type.lowercase() == "trailer"
                }?.key

                movieDetailsResponse.toModel(
                    castMemberResponse = creditsResponse.cast,
                    imageSize = ImageSize.X_LARGE,
                    trailerYoutubeKey = trailerYoutubeKey
                )
            }
        }
    }
}