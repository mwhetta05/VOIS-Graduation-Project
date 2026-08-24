package com.vois.githubusersearch.data.model

import com.google.gson.annotations.SerializedName

/**
 * UserSearchResponse - Response model for GitHub user search API
 * 
 * This is the top-level response object returned when searching for users.
 * It wraps the list of user results along with metadata about the search.
 * 
 * API Endpoint: GET https://api.github.com/search/users?q={query}&page={page}
 * 
 * Example Response:
 * {
 *   "total_count": 150,
 *   "incomplete_results": false,
 *   "items": [...]
 * }
 * 
 * @property totalCount Total number of users matching the search query
 * @property incompleteResults Whether the search results are incomplete (timeout/limits)
 * @property items List of user objects matching the search criteria
 * 
 * @see GitHubUser
 * @author VOIS Graduate Program
 */
data class UserSearchResponse(
    @SerializedName("total_count")
    val totalCount: Int,
    
    @SerializedName("incomplete_results")
    val incompleteResults: Boolean,
    
    @SerializedName("items")
    val items: List<GitHubUser>
)
