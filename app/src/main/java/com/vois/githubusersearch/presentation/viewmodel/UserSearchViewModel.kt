package com.vois.githubusersearch.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vois.githubusersearch.data.model.GitHubUser
import com.vois.githubusersearch.data.model.UserDetails
import com.vois.githubusersearch.data.repository.GitHubRepository
import com.vois.githubusersearch.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for managing user search and user details state
 */
@HiltViewModel
class UserSearchViewModel @Inject constructor(
    private val repository: GitHubRepository
) : ViewModel() {
    
    // State for search results
    private val _searchState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchState: StateFlow<SearchState> = _searchState.asStateFlow()
    
    // State for user details
    private val _userDetailsState = MutableStateFlow<UserDetailsState>(UserDetailsState.Initial)
    val userDetailsState: StateFlow<UserDetailsState> = _userDetailsState.asStateFlow()
    
    // Current search query
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    
    /**
     * Update the search query
     */
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }
    
    /**
     * Search for GitHub users
     * @param query Search query string
     */
    fun searchUsers(query: String) {
        if (query.isBlank()) {
            _searchState.value = SearchState.Initial
            return
        }
        
        viewModelScope.launch {
            _searchState.value = SearchState.Loading
            
            when (val result = repository.searchUsers(query)) {
                is Resource.Success -> {
                    val users = result.data?.items ?: emptyList()
                    _searchState.value = if (users.isEmpty()) {
                        SearchState.Empty
                    } else {
                        SearchState.Success(users)
                    }
                }
                is Resource.Error -> {
                    _searchState.value = SearchState.Error(result.message ?: "Unknown error occurred")
                }
                is Resource.Loading -> {
                    _searchState.value = SearchState.Loading
                }
            }
        }
    }
    
    /**
     * Get detailed information for a specific user
     * @param username GitHub username
     */
    fun getUserDetails(username: String) {
        viewModelScope.launch {
            _userDetailsState.value = UserDetailsState.Loading
            
            when (val result = repository.getUserDetails(username)) {
                is Resource.Success -> {
                    result.data?.let {
                        _userDetailsState.value = UserDetailsState.Success(it)
                    } ?: run {
                        _userDetailsState.value = UserDetailsState.Error("User data not found")
                    }
                }
                is Resource.Error -> {
                    _userDetailsState.value = UserDetailsState.Error(result.message ?: "Unknown error occurred")
                }
                is Resource.Loading -> {
                    _userDetailsState.value = UserDetailsState.Loading
                }
            }
        }
    }
    
    /**
     * Reset user details state
     */
    fun resetUserDetailsState() {
        _userDetailsState.value = UserDetailsState.Initial
    }
    
    /**
     * Clear search results
     */
    fun clearSearch() {
        _searchQuery.value = ""
        _searchState.value = SearchState.Initial
    }
}

/**
 * Sealed class representing the state of user search
 */
sealed class SearchState {
    object Initial : SearchState()
    object Loading : SearchState()
    object Empty : SearchState()
    data class Success(val users: List<GitHubUser>) : SearchState()
    data class Error(val message: String) : SearchState()
}

/**
 * Sealed class representing the state of user details
 */
sealed class UserDetailsState {
    object Initial : UserDetailsState()
    object Loading : UserDetailsState()
    data class Success(val user: UserDetails) : UserDetailsState()
    data class Error(val message: String) : UserDetailsState()
}
