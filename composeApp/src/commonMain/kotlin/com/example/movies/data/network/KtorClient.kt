package com.example.movies.data.network

import com.example.movies.data.network.model.CreditsResponse
import com.example.movies.data.network.model.MovieResponse
import com.example.movies.data.network.model.MoviesListResponse
import com.example.movies.data.network.model.VideosListResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.SIMPLE
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json


private const val BASE_URL = "https://api.themoviedb.org"
const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p"

class KtorClient {
    private val client = HttpClient {
        install(ContentNegotiation) {
            json(
                Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                }
            )
        }

        install(Auth) {
            bearer {
                loadTokens {
                    BearerTokens(
                        accessToken = "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiIwZDI1ZTExOWIwODBkNzMyNjMyZWVjMTM2MmEyMzZhYyIsIm5iZiI6MTcyNTI5MjUwOC4xNDUsInN1YiI6IjY2ZDVkZmRjNmM0MjFkZGMzNDZhYjk4ZSIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.8FTFZLuCZkgj2gR8hWP5MNGhxJnPdio2QGIzEfLGPWY",
                        refreshToken = ""
                    )
                }
            }
        }

        install(Logging) {
            logger = Logger.SIMPLE
            level = LogLevel.ALL
            sanitizeHeader { header -> header == HttpHeaders.Authorization }
        }
    }

    suspend fun getMovies(
        category: String,
    ): MoviesListResponse {
        return client.get("$BASE_URL/3/movie/$category") {
            addLanguageParam()
        }.body()
    }

    suspend fun getMovieDetails(movieId: Int): MovieResponse {
        return client.get("$BASE_URL/3/movie/$movieId") {
            addLanguageParam()
        }.body()
    }

    suspend fun getCredits(movieId: Int): CreditsResponse {
        return client.get("$BASE_URL/3/movie/$movieId/credits") {
            addLanguageParam()
        }.body()
    }

    suspend fun getVideos(movieId: Int): VideosListResponse {
        return client.get("$BASE_URL/3/movie/$movieId/videos") {
            this.addLanguageParam()
        }.body()
    }

    private fun HttpRequestBuilder.addLanguageParam(language: String = "en-US") {
        parameter("language", language)
    }

}