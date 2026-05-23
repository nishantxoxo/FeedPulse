
package com.example.feedstream.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.feedstream.data.Feed
import com.example.feedstream.data.Post
import com.example.feedstream.data.User
import com.example.feedstream.data.FeedFollow
import com.example.feedstream.data.RetrofitClient
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    val apiKey = mutableStateOf<String?>(null)
    val posts = mutableStateOf<List<Post>>(emptyList())
    val feeds = mutableStateOf<List<Feed>>(emptyList())
    val error = mutableStateOf<String?>(null)

    fun registerUser(name: String) {
        viewModelScope.launch {
            try {
                val user = RetrofitClient.api.createUser(mapOf("name" to name))
                // Format the header exactly as your API expects
                apiKey.value = "ApiKey ${user.apiKey}"
                fetchFeeds()
                fetchPosts()
            } catch (e: Exception) {
                error.value = e.message
            }
        }
    }

    fun fetchFeeds() {
        viewModelScope.launch {
            try {
                feeds.value = RetrofitClient.api.getFeeds()
            } catch (e: Exception) {
                error.value = e.message
            }
        }
    }

    fun fetchPosts() {
        viewModelScope.launch {
            try {
                apiKey.value?.let { key ->
                    posts.value = RetrofitClient.api.getPosts(key)
                }
            } catch (e: Exception) {
                error.value = e.message
            }
        }
    }

    fun followFeed(feedId: String) {
        viewModelScope.launch {
            try {
                apiKey.value?.let { key ->
                    RetrofitClient.api.followFeed(key, mapOf("feed_id" to feedId))
                    // Refresh posts after following a new feed
                    fetchPosts()
                }
            } catch (e: Exception) {
                error.value = e.message
            }
        }
    }
}