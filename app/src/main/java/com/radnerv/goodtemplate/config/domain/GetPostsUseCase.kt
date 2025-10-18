package com.radnerv.goodtemplate.config.domain

import com.radnerv.goodtemplate.config.IIPlaceHolderService
import com.radnerv.goodtemplate.data.Post
import com.radnerv.goodtemplate.data.impl.PlaceHolderService
import com.radnerv.goodtemplate.tool.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.koin.core.annotation.Provided

class GetPostsUseCase(
    @Provided private val placeHolderService: IIPlaceHolderService
) {
    fun execute(): Flow<Result<List<Post>>> = flow {
        emit(placeHolderService.getPosts())
    }
}