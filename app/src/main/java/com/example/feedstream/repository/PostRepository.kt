package com.example.feedstream.repository

import com.example.feedstream.api.RetrofitClient

class PostRepository {

    suspend fun fetchPosts(
        token:String
    )=
        RetrofitClient
            .api
            .getPosts(token)

}