# SkillForge

A modern Android learning platform built with Kotlin and Jetpack Compose as part of the Android Developer Assessment.

## Tech Stack

* Kotlin
* Jetpack Compose
* MVVM Architecture
* Retrofit
* Kotlin Coroutines
* Coil
* Material 3
* Navigation Compose
* StateFlow

## Features

* Browse course categories
* View popular courses
* Course details screen
* Instructor information
* Lesson listing with Free and Locked states
* Lesson player screen
* Loading and error handling
* Real API integration
* Responsive Compose UI

## API

Data is fetched from:

https://raw.githubusercontent.com/android-assesment/notes/refs/heads/main/data.json

The application consumes a nested JSON structure:

* Categories

  * Courses

    * Lessons

## AI Usage

AI tools were used throughout development to accelerate implementation, debugging, and architecture decisions.

### AI Tools Used

* Google Gemini
* ChatGPT
* Antigravity

### Example Prompts

#### Prompt 1

Build the SkillForge Android application using Kotlin, Jetpack Compose, MVVM architecture, Retrofit, Coroutines, and Material 3. Recreate the provided UI designs as closely as possible.

#### Prompt 2

Generate Retrofit models and repository implementation for a nested JSON structure containing categories, courses, instructors, and lessons.

#### Prompt 3

Fix build errors related to Material 3 Compose APIs and provide compatible implementations for the current Compose version.

### What AI Got Right

AI significantly accelerated development by generating:

* MVVM project structure
* Navigation setup
* Retrofit integration
* Compose UI layouts
* Repository and ViewModel scaffolding

This reduced development time and helped quickly implement the required screens.

### What AI Got Wrong

AI occasionally generated code that was incompatible with the project's Compose and Material 3 versions. Some generated code also relied on placeholder implementations and mock data before being connected to the real API.

### How It Was Fixed

* Replaced placeholder repository implementations with real API integration.
* Updated imports and APIs to match project dependency versions.
* Added proper font resources and typography configuration.
* Tested navigation and data flow across all screens.
* Implemented meaningful unit testing for ViewModel behavior.

## Architecture

```text
data/
├── remote/
├── repository/

domain/
├── model/
├── repository/

presentation/
├── home/
├── course/
├── lesson/

ui/
├── theme/

navigation/
```

## Testing

The project includes unit testing for ViewModel state handling and repository-driven data flows.

## Build & Run

1. Clone the repository.
2. Open the project in Android Studio.
3. Sync Gradle.
4. Run the application on an emulator or physical device.

## Author

Sagar SV
