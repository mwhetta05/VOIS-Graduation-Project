package com.vois.githubusersearch.presentation.navigation

/**
 * Screen - Sealed class representing all navigation destinations in the app
 * 
 * This class defines the navigation routes and provides type-safe navigation
 * throughout the application. Each screen has a unique route string.
 * 
 * Navigation Pattern:
 * - Simple routes for static screens (e.g., "search")
 * - Parameterized routes for dynamic screens (e.g., "user_details/{username}")
 * 
 * Benefits:
 * - Centralized route management
 * - Type-safe navigation
 * - Easy refactoring of routes
 * - Clear navigation structure
 * 
 * @property route The navigation route string used by NavHost
 * 
 * @author VOIS Graduate Program
 */
sealed class Screen(val route: String) {
    
    /**
     * Search Screen - Main screen for searching GitHub users
     * Route: "search"
     */
    object Search : Screen("search")
    
    /**
     * User Details Screen - Displays detailed information about a specific user
     * 
     * Route Pattern: "user_details/{username}"
     * Navigation requires a username parameter
     * 
     * Example: "user_details/octocat"
     */
    object UserDetails : Screen("user_details/{username}") {
        /**
         * Creates a navigation route with the provided username
         * 
         * @param username GitHub username to view details for
         * @return Complete route string with username parameter
         * 
         * Example: createRoute("octocat") returns "user_details/octocat"
         */
        fun createRoute(username: String): String {
            return "user_details/$username"
        }
    }
    
    companion object {
        /**
         * Constant for the username argument key
         * Used to extract username from navigation arguments
         */
        const val USERNAME_ARG = "username"
    }
}
