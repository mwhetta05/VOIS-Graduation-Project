package com.vois.githubusersearch.data.model

import com.google.gson.annotations.SerializedName

/**
 * GitHubUser - Data model representing a GitHub user in search results
 * 
 * This model represents a simplified user object returned from the GitHub Search Users API.
 * It contains basic user information displayed in the search results list.
 * 
 * API Endpoint: GET https://api.github.com/search/users?q={query}
 * 
 * @property id Unique identifier for the GitHub user
 * @property login GitHub username (login handle)
 * @property avatarUrl URL to the user's profile avatar image
 * @property url API URL to fetch more details about this user
 * @property htmlUrl Web URL to the user's GitHub profile page
 * @property type Type of account (User, Organization, etc.)
 * @property score Relevance score from the search algorithm (optional)
 * 
 * @author VOIS Graduate Program
 */
data class GitHubUser(
    @SerializedName("id")
    val id: Long,
    
    @SerializedName("login")
    val login: String,
    
    @SerializedName("avatar_url")
    val avatarUrl: String?,
    
    @SerializedName("url")
    val url: String,
    
    @SerializedName("html_url")
    val htmlUrl: String,
    
    @SerializedName("type")
    val type: String,
    
    @SerializedName("score")
    val score: Double? = null
)
