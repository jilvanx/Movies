package com.example.movies.domain.model

data class MovieSection(
    val movies: List<Movie>,
    val sectionType: SectionType
) {
    enum class SectionType(val value: String) {
        POPULAR("popular"),
        TOP_RATED("top_rated"),
        UPCOMING("upcoming")
    }
}
