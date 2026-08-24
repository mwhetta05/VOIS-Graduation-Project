package com.vois.githubusersearch.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.vois.githubusersearch.presentation.screen.SearchScreen
import com.vois.githubusersearch.presentation.screen.UserDetailsScreen
import com.vois.githubusersearch.presentation.viewmodel.UserSearchViewModel

/**
 * NavGraph - Defines the navigation graph for the entire application
 * 
 * This composable sets up all navigation routes, transitions, and argument passing.
 * It uses Jetpack Navigation Compose for declarative navigation.
 * 
 * Architecture:
 * - Single ViewModel instance shared across screens for data consistency
 * - Type-safe navigation with sealed class routes
 * - Automatic back stack management
 * 
 * Navigation Flow:
 * 1. App starts at Search screen
 * 2. User searches and clicks a result
 * 3. Navigate to UserDetails screen with username parameter
 * 4. User presses back to return to Search screen
 * 
 * @param navController The navigation controller managing the back stack
 * @param startDestination The initial screen route (defaults to Search)
 * 
 * @author VOIS Graduate Program
 */
@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Search.route
) {
    // Single ViewModel instance shared across all screens
    // This ensures data consistency and prevents redundant API calls
    val viewModel: UserSearchViewModel = hiltViewModel()
    
    // Define the navigation graph
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Search Screen Route
        // Route: "search"
        // This is the main entry point of the app
        composable(route = Screen.Search.route) {
            SearchScreen(
                viewModel = viewModel,
                onUserClick = { username ->
                    // Navigate to user details when a user is clicked
                    // Pass username as part of the route
                    navController.navigate(Screen.UserDetails.createRoute(username))
                }
            )
        }
        
        // User Details Screen Route
        // Route: "user_details/{username}"
        // Displays detailed information about a specific GitHub user
        composable(
            route = Screen.UserDetails.route,
            arguments = listOf(
                // Define the username argument
                navArgument(Screen.USERNAME_ARG) {
                    type = NavType.StringType // Username is a String
                }
            )
        ) { backStackEntry ->
            // Extract username from navigation arguments
            val username = backStackEntry.arguments?.getString(Screen.USERNAME_ARG) ?: ""
            
            // Display user details screen
            UserDetailsScreen(
                viewModel = viewModel,
                username = username,
                onNavigateBack = {
                    // Pop back stack to return to previous screen
                    navController.popBackStack()
                }
            )
        }
    }
}
