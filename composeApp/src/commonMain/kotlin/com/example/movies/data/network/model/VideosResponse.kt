package com.example.movies.data.network.model

import kotlinx.serialization.Serializable

@Serializable
data class VideosListResponse(
    val id: Int,
    val results: List<VideosResponse>
)

@Serializable
data class VideosResponse(
    val id: String,
    val name: String,
    val key: String,
    val site: String,
    val type: String
)