package com.example.feedstream.data

import com.google.gson.annotations.SerializedName

data class User(
    val id: String,
    @SerializedName("created_at") val createdAt: String,
    @SerializedName("updated_at") val updatedAt: String,
    val name: String,
    @SerializedName("api_key") val apiKey: String
)

data class Feed(
    val id: String,
    val name: String,
    val url: String
)

data class FeedFollow(
    val id: String,
    @SerializedName("feed_id") val feedId: String
)

data class Post(
    val id: String,
    val title: String,
    val description: String?,
    val url: String,
    @SerializedName("published_at") val publishedAt: String
)