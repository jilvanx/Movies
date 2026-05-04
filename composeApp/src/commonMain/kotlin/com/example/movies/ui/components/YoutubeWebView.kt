package com.example.movies.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun YoutubeWebView(
    url: String,
    modifier: Modifier = Modifier
)