package com.example.movies.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color

// Dark Color Palette
val Primary80 = Color(0xFFE50914)
val BackgroundDark = Color(0xFF121212)
val SurfaceDark = Color(0xFF1E1E1E)
val TextPrimaryDark = Color(0xFFFFFFFF)


// Light Color Palette
val Primary40 = Color(0xFFC62828)
val BackgroundLight = Color(0xFFFCFCFC)
val SurfaceLight = Color(0xFFF4F4F4)
val TextPrimaryLight = Color(0xFF121212)

// Common Colors
val ColorError = Color(0xFFF24E1E)
val Neutral60 = Color(0xFF8A91A8)


internal val AppDarkColorScheme = darkColorScheme(
    primary = Primary80,
    onPrimary = Color.White,
    background = BackgroundDark,
    onBackground = TextPrimaryDark,
    surface = SurfaceDark,
    onSurface = TextPrimaryDark,
    secondary = Neutral60,
    onSecondary = TextPrimaryDark,
    error = ColorError,
    onError = Color.White
)

internal val AppLightColorScheme = darkColorScheme(
    primary = Primary40,
    onPrimary = Color.White,
    background = BackgroundLight,
    onBackground = TextPrimaryLight,
    surface = SurfaceLight,
    onSurface = TextPrimaryLight,
    secondary = Neutral60,
    onSecondary = TextPrimaryLight,
    error = ColorError,
    onError = Color.White
)