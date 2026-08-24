package com.vois.githubusersearch.data.repository

import com.vois.githubusersearch.data.api.GitHubApiService
import com.vois.githubusersearch.data.model.UserDetails
import com.vois.githubusersearch.data.model.UserSearchResponse
import com.vois.githubusersearch.util.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository for handling GitHub API data operations
 */
@Singleton
class GitHubRepository @Inject constructor(
    private val apiService: GitHubApiService
) {
    
    /**
     * Search for GitHub users
     * @param query Search query string
     * @param page Page number for pagination
     * @return Resource containing search results or error
     */
    suspend fun searchUsers(query: String, page: Int = 1): Resource<UserSearchResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.searchUsers(query, page)
                if (response.isSuccessful) {
                    response.body()?.let {
                        Resource.Success(it)
                    } ?: Resource.Error("Empty response body")
                } else {
                    Resource.Error("Error: ${response.code()} - ${response.message()}")
                }
            } catch (e: Exception) {
                Resource.Error(e.localizedMessage ?: "An unexpected error occurred")
            }
        }
    }
    
    /**
     * Get detailed information for a specific user
     * @param username GitHub username
     * @return Resource containing user details or error
     */
    suspend fun getUserDetails(username: String): Resource<UserDetails> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getUserDetails(username)
                if (response.isSuccessful) {
                    response.body()?.let {
                        Resource.Success(it)
                    } ?: Resource.Error("Empty response body")
                } else {
                    Resource.Error("Error: ${response.code()} - ${response.message()}")
                }
            } catch (e: Exception) {
                Resource.Error(e.localizedMessage ?: "An unexpected error occurred")
            }
        }
    }
}
