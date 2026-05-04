# Movies

A Kotlin Multiplatform movie app built as a practical learning project for modern Android
development. The app uses a shared Compose Multiplatform codebase to show movie lists, open movie
details, display cast information, and play trailers from YouTube.

This project is designed to be a strong starting point for an Android developer journey because it
includes the tools and patterns used in real applications: networking, dependency injection,
navigation, state handling, image loading, theming, and platform-specific code.

## What The App Does

- Shows movie sections for Popular, Top Rated, and Upcoming movies.
- Fetches data from The Movie Database API.
- Opens a details screen for each movie.
- Displays poster, rating, runtime, release year, genres, overview, and cast.
- Plays movie trailers inside a bottom sheet using a WebView.
- Shares most UI and business logic between Android and iOS.

## Tech Stack

| Area                 | Technology                    | How it is used                                                             |
|----------------------|-------------------------------|----------------------------------------------------------------------------|
| Language             | Kotlin                        | Main language for shared app logic and UI.                                 |
| Multiplatform        | Kotlin Multiplatform          | Shares common code across Android and iOS.                                 |
| UI                   | Compose Multiplatform         | Builds the movie list, details screen, components, and theme.              |
| Design System        | Material 3                    | Provides app surfaces, buttons, typography, colors, and layout components. |
| Navigation           | Navigation Compose            | Handles screen navigation with typed routes.                               |
| Dependency Injection | Koin                          | Provides the network client, repository, and ViewModels.                   |
| Networking           | Ktor Client                   | Calls TMDB endpoints for movie lists, details, credits, and videos.        |
| Serialization        | kotlinx.serialization         | Converts API JSON responses into Kotlin data classes.                      |
| Async Work           | Kotlin Coroutines             | Runs network requests and parallel API calls off the main thread.          |
| State Management     | ViewModel + StateFlow         | Exposes loading, success, and error UI states to Compose screens.          |
| Image Loading        | Coil 3                        | Loads movie posters and cast images from remote URLs.                      |
| Icons                | Eva Icons for Compose         | Adds visual icons for rating, duration, date, play, and navigation.        |
| Date/Time            | kotlinx-datetime              | Supports multiplatform date and time handling.                             |
| Web Content          | compose-webview-multiplatform | Shows YouTube trailers inside the app.                                     |
| Android Platform     | Android Gradle Plugin         | Builds the Android app target.                                             |
| iOS Platform         | Xcode + SwiftUI entry point   | Hosts the shared Compose UI on iOS.                                        |

## Architecture

The project uses **MVVM (Model-View-ViewModel)** with a small repository layer. This keeps the UI
focused on rendering state, while the ViewModels handle screen logic and the repository handles data
access.

### MVVM In This Project

```text
View / Compose UI
MoviesListScreen, MovieDetailsScreen
        ↓ observes StateFlow
ViewModel
MoviesListViewModel, MovieDetailViewModel
        ↓ calls repository
Repository
MoviesRepository
        ↓ calls network client
Data Source
KtorClient + TMDB API
        ↓ maps responses
Model
Movie, MovieSection, Genre, CastMember
```

| MVVM Layer | Project files | Responsibility |
| --- | --- | --- |
| Model | `domain/model` | Represents the data used by the app UI, such as movies, genres, sections, and cast members. |
| View | `ui/movies`, `ui/moviedetail`, `ui/components` | Compose screens and reusable components that render UI based on state. |
| ViewModel | `MoviesListViewModel`, `MovieDetailViewModel` | Loads data, handles screen state, and exposes `StateFlow` to the UI. |
| Repository | `MoviesRepository` | Coordinates API calls and maps remote data into domain models. |
| Data Source | `KtorClient`, `data/network/model` | Performs HTTP requests and defines serialized API response models. |

The UI never calls Ktor directly. Instead, Compose screens collect state from their ViewModel, the
ViewModel asks the repository for data, and the repository uses `KtorClient` to fetch data from TMDB.
This separation makes each part easier to understand, test, and replace as the project grows.

The project follows this folder structure:

```text
composeApp/src/commonMain/kotlin/com/example/movies
├── data
│   ├── mapper          # Converts network responses into domain models
│   ├── network         # Ktor client and API response models
│   └── repository      # Data access layer used by ViewModels
├── di                  # Koin modules for dependency injection
├── domain/model        # App models used by the UI
├── navigation          # Typed app routes
├── ui
│   ├── components      # Reusable Compose components
│   ├── moviedetail     # Movie details screen and ViewModel
│   ├── movies          # Movie list screen and ViewModel
│   └── theme           # Colors, typography, shapes, and app theme
└── utils               # Shared utility contracts
```

Platform-specific implementations live in:

- `composeApp/src/androidMain` for Android code.
- `composeApp/src/iosMain` for iOS code.
- `iosApp` for the native iOS application entry point.

## Important Learning Points

### Networking With Ktor

`KtorClient` is responsible for calling the TMDB API. It uses:

- `ContentNegotiation` with `kotlinx.serialization`.
- Bearer token authentication.
- Request logging.
- Shared API calls that work from common Kotlin code.
- Platform engines: OkHttp on Android and Darwin on iOS.

### Dependency Injection With Koin

The app registers dependencies in small modules:

- `networkModule` provides `KtorClient`.
- `dataModule` provides `MoviesRepository`.
- `viewModelModule` provides `MoviesListViewModel` and `MovieDetailViewModel`.

This keeps object creation out of the screens and makes the project easier to grow.

### Navigation

Navigation is handled with Navigation Compose and typed routes:

- `MoviesList` is the start destination.
- `MovieDetail(id)` receives the selected movie ID.
- `SavedStateHandle.toRoute()` reads route arguments inside the details ViewModel.

### UI State

Each screen has a ViewModel that exposes a sealed UI state:

- `Loading`
- `Success`
- `Error`

Compose collects this state with lifecycle-aware APIs and renders the correct UI.

### Shared UI

Most of the UI is written once in `commonMain` using Compose Multiplatform. Android and iOS can both
reuse the same screens, components, theme, repository, models, and ViewModels.

## Requirements

- Android Studio with Kotlin Multiplatform support.
- JDK 11 or newer.
- Xcode for running the iOS app.
- Internet access for loading movie data and images.

## Run The Android App

Use Android Studio's run configuration, or build from the terminal:

```shell
./gradlew :composeApp:assembleDebug
```

On Windows:

```shell
.\gradlew.bat :composeApp:assembleDebug
```

## Run The iOS App

Open the `iosApp` directory in Xcode and run the iOS target from there.

## Notes

This is a learning project, so it intentionally keeps the architecture approachable. Before using
the app in production, move API credentials out of source code and into a secure configuration
system.

## Why This Project Matters

This app is a compact playground for building real mobile development habits. By working through it,
you can practice how screens talk to ViewModels, how repositories hide data sources, how Ktor
fetches remote data, how Koin wires the app together, and how Compose turns state into UI.

## Author 👨🏻‍💻

[@jilvanx](https://jilvanx.dev)
