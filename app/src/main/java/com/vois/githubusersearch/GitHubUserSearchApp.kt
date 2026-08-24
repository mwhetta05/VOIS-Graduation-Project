package com.vois.githubusersearch

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * GitHubUserSearchApp - Application class for the entire app
 * 
 * This class is instantiated before any other class when the app starts.
 * It serves as the base container for the application and enables dependency injection.
 * 
 * Key Features:
 * - @HiltAndroidApp: Triggers Hilt code generation including a base class for your application
 * - Serves as the dependency injection container for the entire app
 * - Lifecycle is tied to the entire application process
 * 
 * Important Notes:
 * - This class must be declared in AndroidManifest.xml as the application name
 * - Hilt components are generated at compile time based on this annotation
 * - All Hilt dependencies are available throughout the app lifecycle
 * 
 * @author VOIS Graduate Program
 */
@HiltAndroidApp
class GitHubUserSearchApp : Application() {
    // No additional initialization required
    // Hilt handles all dependency injection setup automatically
}
