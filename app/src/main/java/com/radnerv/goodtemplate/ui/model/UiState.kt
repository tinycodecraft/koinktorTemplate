package com.radnerv.goodtemplate.ui.model

import com.radnerv.goodtemplate.data.Post

data class UiState<T:Any>(
    val isLoading: Boolean=false,
    val data: T?= null,
    val error: String= "",
    val posts: List<Post> = emptyList<Post>()
)