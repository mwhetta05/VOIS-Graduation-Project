package com.vois.githubusersearch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.vois.githubusersearch.presentation.navigation.NavGraph
import com.vois.githubusersearch.ui.theme.GitHubUserSearchTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * MainActivity - Entry point of the application
 * 
 * This activity serves as the single host for the entire Compose-based UI.
 * It uses Jetpack Compose for modern declarative UI and Hilt for dependency injection.
 * 
 * Key Features:
 * - @AndroidEntryPoint: Enables Hilt dependency injection for this activity
 * - Edge-to-edge display support for modern Android UI
 * - Navigation handled through Jetpack Navigation Compose
 * 
 * @author VOIS Graduate Program
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    
    /**
     * Called when the activity is first created
     * Sets up the Compose UI and navigation
     * 
     * @param savedInstanceState Bundle containing the activity's previously saved state
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Enable edge-to-edge display for modern UI
        enableEdgeToEdge()
        
        // Set up Compose content
        setContent {
            // Apply app theme
            GitHubUserSearchTheme {
                // Surface container with background color
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Create navigation controller for screen navigation
                    val navController = rememberNavController()
                    
                    // Set up navigation graph
                    NavGraph(navController = navController)
                }
            }
        }
    }
}
