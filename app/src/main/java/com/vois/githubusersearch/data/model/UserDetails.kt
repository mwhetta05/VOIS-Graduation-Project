package com.vois.githubusersearch.data.model

import com.google.gson.annotations.SerializedName

/**
 * Detailed data model for a GitHub user
 * Endpoint: https://api.github.com/users/{username}
 */
data class UserDetails(
    @SerializedName("id")
    val id: Long,
    
    @SerializedName("login")
    val login: String,
    
    @SerializedName("avatar_url")
    val avatarUrl: String?,
    
    @SerializedName("name")
    val name: String?,
    
    @SerializedName("company")
    val company: String?,
    
    @SerializedName("blog")
    val blog: String?,
    
    @SerializedName("location")
    val location: String?,
    
    @SerializedName("email")
    val email: String?,
    
    @SerializedName("bio")
    val bio: String?,
    
    @SerializedName("twitter_username")
    val twitterUsername: String?,
    
    @SerializedName("public_repos")
    val publicRepos: Int,
    
    @SerializedName("public_gists")
    val publicGists: Int,
    
    @SerializedName("followers")
    val followers: Int,
    
    @SerializedName("following")
    val following: Int,
    
    @SerializedName("created_at")
    val createdAt: String,
    
    @SerializedName("updated_at")
    val updatedAt: String,
    
    @SerializedName("html_url")
    val htmlUrl: String,
    
    @SerializedName("type")
    val type: String
)
