package com.vois.githubusersearch.util

/**
 * Resource - Generic sealed class to represent the state of a data operation
 * 
 * This wrapper class is used to handle different states of asynchronous operations,
 * particularly for API calls. It provides a type-safe way to handle loading,
 * success, and error states throughout the app.
 * 
 * Usage Pattern:
 * ```
 * when (resource) {
 *     is Resource.Loading -> showLoadingIndicator()
 *     is Resource.Success -> displayData(resource.data)
 *     is Resource.Error -> showError(resource.message)
 * }
 * ```
 * 
 * Benefits:
 * - Type-safe state management
 * - Eliminates null pointer exceptions
 * - Makes data flow explicit and predictable
 * - Simplifies error handling across the app
 * 
 * @param T The type of data being wrapped
 * @property data The actual data payload (nullable)
 * @property message Optional error or status message
 * 
 * @author VOIS Graduate Program
 */
sealed class Resource<T>(val data: T? = null, val message: String? = null) {
    
    /**
     * Success state - Operation completed successfully with data
     * @param data The successfully retrieved data
     */
    class Success<T>(data: T) : Resource<T>(data)
    
    /**
     * Error state - Operation failed with an error message
     * @param message Description of what went wrong
     * @param data Optional partial data that may still be available
     */
    class Error<T>(message: String, data: T? = null) : Resource<T>(data, message)
    
    /**
     * Loading state - Operation is in progress
     * @param data Optional cached/previous data to display while loading
     */
    class Loading<T>(data: T? = null) : Resource<T>(data)
}
