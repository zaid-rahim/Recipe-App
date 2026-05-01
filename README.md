# RecipeApp

RecipeApp is a Kotlin Android app that fetches recipe categories from TheMealDB API and displays category information with images.

## Features

- Recipe category data model
- TheMealDB API service
- Retrofit networking
- Gson JSON parsing
- Coil image loading
- Category ViewModel with loading/error state
- Compose category UI

## Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- AndroidX Lifecycle ViewModel
- Retrofit
- Gson Converter
- Coil Compose
- Android Gradle Plugin 8.6.1
- Compile SDK 35
- Minimum SDK 24

## API

Base URL:

```text
https://www.themealdb.com/api/json/v1/1/
```

## Project Structure

```text
app/src/main/java/com/example/recipeapp/
├── ApiService.kt
├── Category.kt
├── CategoryVeiwModel.kt
├── MainActivity.kt
└── UserScreen.kt
```

## Setup

1. Open this folder in Android Studio.
2. Sync Gradle.
3. Run the `app` configuration.

## Build

```bash
./gradlew assembleDebug
```

## Run Tests

```bash
./gradlew test
```

## Notes

- The app ID is `com.example.recipeapp`.
- Internet permission is declared in the manifest.
- The API and UI files exist, but the current `MainActivity` does not appear to render `RecipeScreen()`.
