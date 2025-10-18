package com.radnerv.goodtemplate.config

import com.radnerv.goodtemplate.data.Post
import com.radnerv.goodtemplate.tool.Result

interface IIAuthRepository {
    suspend fun getUserNameFor(key: Int): String
}

interface IIPlaceHolderService {

    suspend fun getPosts(): Result<List<Post>>
    suspend fun postPost(post: Post): Result<Post>
}