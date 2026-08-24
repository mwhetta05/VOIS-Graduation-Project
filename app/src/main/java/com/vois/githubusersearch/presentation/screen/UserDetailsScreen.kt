package com.vois.githubusersearch.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.vois.githubusersearch.R
import com.vois.githubusersearch.data.model.UserDetails
import com.vois.githubusersearch.presentation.viewmodel.UserDetailsState
import com.vois.githubusersearch.presentation.viewmodel.UserSearchViewModel
import java.text.SimpleDateFormat
import java.util.*

/**
 * User details screen showing detailed information about a GitHub user
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDetailsScreen(
    viewModel: UserSearchViewModel,
    username: String,
    onNavigateBack: () -> Unit
) {
    val userDetailsState by viewModel.userDetailsState.collectAsState()
    
    LaunchedEffect(username) {
        viewModel.getUserDetails(username)
    }
    
    DisposableEffect(Unit) {
        onDispose {
            viewModel.resetUserDetailsState()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.user_details),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        when (userDetailsState) {
            is UserDetailsState.Initial -> {
                // Show nothing or loading
            }
            is UserDetailsState.Loading -> {
                LoadingState(modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues))
            }
            is UserDetailsState.Success -> {
                UserDetailsContent(
                    user = (userDetailsState as UserDetailsState.Success).user,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }
            is UserDetailsState.Error -> {
                ErrorState(
                    message = (userDetailsState as UserDetailsState.Error).message,
                    onRetry = { viewModel.getUserDetails(username) },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }
        }
    }
}

/**
 * User details content
 */
@Composable
fun UserDetailsContent(
    user: UserDetails,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // User avatar
        AsyncImage(
            model = user.avatarUrl,
            contentDescription = "Avatar of ${user.login}",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // User name
        Text(
            text = user.name ?: user.login,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        
        // Username
        Text(
            text = "@${user.login}",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // Bio
        if (!user.bio.isNullOrBlank()) {
            Text(
                text = user.bio,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
        
        // Stats cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            StatCard(
                label = stringResource(R.string.followers),
                value = user.followers.toString()
            )
            StatCard(
                label = stringResource(R.string.following),
                value = user.following.toString()
            )
            StatCard(
                label = stringResource(R.string.public_repos),
                value = user.publicRepos.toString()
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // User information card
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                // Company
                if (!user.company.isNullOrBlank()) {
                    InfoRow(
                        icon = Icons.Default.Business,
                        label = stringResource(R.string.company),
                        value = user.company
                    )
                }
                
                // Location
                if (!user.location.isNullOrBlank()) {
                    InfoRow(
                        icon = Icons.Default.LocationOn,
                        label = stringResource(R.string.location),
                        value = user.location
                    )
                }
                
                // Email
                if (!user.email.isNullOrBlank()) {
                    InfoRow(
                        icon = Icons.Default.Email,
                        label = stringResource(R.string.email),
                        value = user.email
                    )
                }
                
                // Blog
                if (!user.blog.isNullOrBlank()) {
                    InfoRow(
                        icon = Icons.Default.Link,
                        label = stringResource(R.string.blog),
                        value = user.blog
                    )
                }
                
                // Twitter
                if (!user.twitterUsername.isNullOrBlank()) {
                    InfoRow(
                        icon = Icons.Default.Share,
                        label = "Twitter",
                        value = "@${user.twitterUsername}"
                    )
                }
                
                // Created at
                InfoRow(
                    icon = Icons.Default.DateRange,
                    label = stringResource(R.string.created_at),
                    value = formatDate(user.createdAt)
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
    }
}

/**
 * Stat card component
 */
@Composable
fun StatCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/**
 * Info row component
 */
@Composable
fun InfoRow(
    icon: ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

/**
 * Format ISO date string to readable format
 */
private fun formatDate(dateString: String): String {
    return try {
        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault())
        inputFormat.timeZone = TimeZone.getTimeZone("UTC")
        val date = inputFormat.parse(dateString)
        val outputFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
        date?.let { outputFormat.format(it) } ?: dateString
    } catch (e: Exception) {
        dateString
    }
}
