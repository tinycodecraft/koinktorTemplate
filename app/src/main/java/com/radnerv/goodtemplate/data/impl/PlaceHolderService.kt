package com.radnerv.goodtemplate.data.impl

import com.radnerv.goodtemplate.config.IIPlaceHolderService
import com.radnerv.goodtemplate.data.Post
import com.radnerv.goodtemplate.tool.Result
import com.radnerv.goodtemplate.tool.fetch
import io.ktor.client.HttpClient
import io.ktor.http.ContentType
import io.ktor.http.HttpMethod
import io.ktor.http.contentType
import io.ktor.http.path

class PlaceHolderService(val httpclient: HttpClient) : IIPlaceHolderService {

    override suspend fun getPosts() =
        httpclient.fetch<List<Post>> {
            url { path("/posts") }
            method = HttpMethod.Get
        }

    override suspend fun postPost(post: Post) =
        httpclient.fetch<Post> {
            url { path("/posts") }
            contentType(ContentType.Application.Json)
            method = HttpMethod.Post
        }
}