# GitHub User Search Android App

A modern Android application built with Kotlin and Jetpack Compose that allows users to search for GitHub users and view their detailed profiles.

## Features

- 🔍 Search for GitHub users by username
- 📋 Display search results with user avatars and basic information
- 👤 View detailed user profiles including:
  - Profile picture
  - Name and username
  - Bio
  - Follower/Following counts
  - Public repositories count
  - Location, Company, Email, Blog
  - Twitter username
  - Account creation date
- 🎨 Modern Material Design 3 UI
- 🏗️ Clean Architecture with MVVM pattern
- 🔄 Reactive programming with Kotlin Coroutines and Flow

## Tech Stack

### Language
- **Kotlin** - Modern Android development language

### UI
- **Jetpack Compose** - Modern declarative UI toolkit
- **Material Design 3** - Latest Material Design components
- **Coil** - Image loading library for avatars

### Architecture
- **MVVM** - Model-View-ViewModel pattern
- **Clean Architecture** - Separation of concerns with layers
- **Repository Pattern** - Data layer abstraction

### Networking
- **Retrofit** - Type-safe HTTP client
- **OkHttp** - HTTP client with logging
- **Gson** - JSON parsing

### Dependency Injection
- **Hilt** - Dependency injection framework

### Navigation
- **Navigation Compose** - Type-safe navigation for Compose

### Async Programming
- **Kotlin Coroutines** - Asynchronous programming
- **Flow** - Reactive data streams

## Project Structure

```
app/src/main/java/com/vois/githubusersearch/
├── data/
│   ├── api/
│   │   └── GitHubApiService.kt          # Retrofit API interface
│   ├── model/
│   │   ├── GitHubUser.kt                # User model for search results
│   │   ├── UserDetails.kt               # Detailed user model
│   │   └── UserSearchResponse.kt        # Search API response model
│   └── repository/
│       └── GitHubRepository.kt          # Data repository
├── di/
│   └── NetworkModule.kt                 # Hilt dependency injection module
├── presentation/
│   ├── navigation/
│   │   ├── NavGraph.kt                  # Navigation graph
│   │   └── Screen.kt                    # Screen routes
│   ├── screen/
│   │   ├── SearchScreen.kt              # User search screen
│   │   └── UserDetailsScreen.kt         # User details screen
│   └── viewmodel/
│       └── UserSearchViewModel.kt       # ViewModel for state management
├── ui/
│   └── theme/                           # App theme and styling
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
├── util/
│   └── Resource.kt                      # Resource wrapper for API responses
├── GitHubUserSearchApp.kt               # Application class
└── MainActivity.kt                      # Main activity
```

## GitHub API Endpoints Used

1. **Search Users**
   - Endpoint: `https://api.github.com/search/users?q={query}&page={page}`
   - Method: GET
   - Description: Search for GitHub users

2. **Get User Details**
   - Endpoint: `https://api.github.com/users/{username}`
   - Method: GET
   - Description: Get detailed information about a specific user

## Requirements Met

### Mandatory Requirements ✅
- ✅ Built with Kotlin
- ✅ Uses Jetpack Compose for UI
- ✅ Implements GitHub Search Users API
- ✅ Displays user ID, profile picture, and additional fields
- ✅ Navigates to details screen on user click
- ✅ Shows user details using GitHub User Details API
- ✅ Uses third-party libraries (Retrofit, Coil, Hilt, etc.)

### Architecture & Best Practices ✅
- ✅ MVVM architecture pattern
- ✅ Repository pattern for data layer
- ✅ Dependency injection with Hilt
- ✅ Reactive state management with Flow
- ✅ Proper error handling
- ✅ Material Design 3 components
- ✅ Type-safe navigation

## Setup Instructions

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- JDK 17 or later
- Android SDK 24 (Minimum) to 34 (Target)
- Internet connection for API calls

### Installation Steps

1. **Clone or Download the Project**
   ```bash
   # If using git
   git clone <repository-url>
   cd GitHubUserSearch
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the project directory and select it

3. **Sync Gradle**
   - Android Studio will automatically prompt to sync Gradle
   - Click "Sync Now" or wait for automatic sync
   - Wait for all dependencies to download

4. **Run the App**
   - Connect an Android device via USB or start an Android emulator
   - Click the "Run" button (green play icon) in Android Studio
   - Select your target device
   - Wait for the app to build and install

### Troubleshooting

**Gradle Sync Issues**
- Ensure you have a stable internet connection
- Try: File → Invalidate Caches / Restart
- Check that JDK 17 is configured: File → Project Structure → SDK Location

**Build Errors**
- Clean project: Build → Clean Project
- Rebuild project: Build → Rebuild Project
- Check that all dependencies are downloaded

**Runtime Issues**
- Ensure device/emulator has internet connectivity
- Check that the device API level is 24 or higher
- Enable developer options and USB debugging on physical devices

## Usage

1. **Search for Users**
   - Launch the app
   - Enter a GitHub username in the search bar
   - Press the search button or hit enter on keyboard
   - View the list of matching users

2. **View User Details**
   - Tap on any user from the search results
   - View comprehensive user information
   - Press the back button to return to search

## API Rate Limiting

The GitHub API has rate limits for unauthenticated requests:
- 60 requests per hour per IP address

For higher rate limits, you can add a personal access token in the `NetworkModule.kt` file.

## Future Enhancements (Optional Features)

Potential features that could be added:
- Pagination for search results (load more on scroll)
- Local caching of search results
- Unit and UI tests
- Dark/Light theme toggle
- Search history
- Favorite users
- Share user profiles
- Pull to refresh

## License

This project is created for educational purposes as part of an internship program.

## Author

VOIS Graduate Internship Program 2026

## Acknowledgments

- GitHub REST API Documentation
- Android Jetpack Compose Documentation
- Material Design 3 Guidelines
