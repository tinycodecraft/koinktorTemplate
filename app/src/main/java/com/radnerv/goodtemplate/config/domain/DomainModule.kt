package com.radnerv.goodtemplate.config.domain

import com.radnerv.goodtemplate.config.IIAuthRepository
import com.radnerv.goodtemplate.config.IIPlaceHolderService
import com.radnerv.goodtemplate.data.impl.AuthRepository
import com.radnerv.goodtemplate.data.impl.PlaceHolderService
import org.koin.core.annotation.Factory
import org.koin.core.annotation.Module

@Module
class DomainModule {
    @Factory
    fun provideGetUserNameUseCase(authRepository: IIAuthRepository): GetUserNameUseCase{
    return GetUserNameUseCase(authRepository)
    }

    @Factory
    fun provideGetPostsUseCase(placeHolderService: IIPlaceHolderService): GetPostsUseCase {
        return GetPostsUseCase(placeHolderService)
    }
}