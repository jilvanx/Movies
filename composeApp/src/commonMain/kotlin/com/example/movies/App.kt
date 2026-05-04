package com.example.movies

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.movies.di.dataModule
import com.example.movies.di.networkModule
import com.example.movies.di.viewModelModule
import com.example.movies.navigation.AppRoutes
import com.example.movies.ui.moviedetail.MovieDetailsRoute
import com.example.movies.ui.movies.MoviesListRoute
import com.example.movies.ui.theme.MoviesAppTheme
import org.koin.compose.KoinApplication
import org.koin.dsl.koinConfiguration

@Composable
@Preview
fun App() {
    KoinApplication(configuration = koinConfiguration(declaration = {
        modules(
            networkModule,
            dataModule,
            viewModelModule
        )
    }), content = {
        MoviesAppTheme {
            val navController = rememberNavController()
            NavHost(navController, startDestination = AppRoutes.MoviesList) {
                composable<AppRoutes.MoviesList> {
                    MoviesListRoute(
                        navigateToMovieDetails = { movieId ->
                            navController.navigate(AppRoutes.MovieDetail(movieId))
                        }
                    )
                }

                composable<AppRoutes.MovieDetail> {
                    MovieDetailsRoute(
                        navigationBack = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    })
}