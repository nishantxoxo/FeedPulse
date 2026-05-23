package com.example.feedstream.data

import retrofit2.http.*
import com.example.feedstream.data.User
import com.example.feedstream.data.Feed
import com.example.feedstream.data.FeedFollow
import com.example.feedstream.data.Post

interface ApiService {
    @POST("/v1/users")
    suspend fun createUser(@Body request: Map<String, Any>): User

    @GET("/v1/feeds")
    suspend fun getFeeds(): List<Feed>

    @POST("/v1/feed_follows")
    suspend fun followFeed(
        @Header("Authorization") apiKey: String,
        @Body request: Map<String, Any>
    ): FeedFollow

    @GET("/v1/posts")
    suspend fun getPosts(
        @Header("Authorization") apiKey: String,
        @Query("limit") limit: Int = 50
    ): List<Post>
}