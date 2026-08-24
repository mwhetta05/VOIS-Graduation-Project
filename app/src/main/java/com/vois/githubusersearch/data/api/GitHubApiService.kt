package com.vois.githubusersearch.data.api

import com.vois.githubusersearch.data.model.UserDetails
import com.vois.githubusersearch.data.model.UserSearchResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Retrofit API service interface for GitHub API endpoints
 */
interface GitHubApiService {
    
    /**
     * Search for GitHub users
     * @param query Search query string
     * @param page Page number for pagination (default: 1)
     * @param perPage Results per page (default: 30, max: 100)
     * @return Response containing search results
     */
    @GET("search/users")
    suspend fun searchUsers(
        @Query("q") query: String,
        @Query("page") page: Int = 1,
        @Query("per_page") perPage: Int = 30
    ): Response<UserSearchResponse>
    
    /**
     * Get detailed information for a specific user
     * @param username GitHub username
     * @return Response containing user details
     */
    @GET("users/{username}")
    suspend fun getUserDetails(
        @Path("username") username: String
    ): Response<UserDetails>
    
    companion object {
        const val BASE_URL = "https://api.github.com/"
    }
}
