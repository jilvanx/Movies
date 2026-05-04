package com.example.movies.ui.components

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.multiplatform.webview.web.LoadingState
import com.multiplatform.webview.web.WebView
import com.multiplatform.webview.web.rememberWebViewState

@Composable
actual fun YoutubeWebView(
    url: String,
    modifier: Modifier
) {
    val state = rememberWebViewState(url)

    val loadingState = state.loadingState

    if (loadingState is LoadingState.Loading) {
        CircularProgressIndicator()
    }

    WebView(
        state = state,
        modifier = modifier
    )
}