package com.radnerv.goodtemplate.config.domain

import com.radnerv.goodtemplate.config.IIAuthRepository
import com.radnerv.goodtemplate.data.impl.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.koin.core.annotation.Provided

class GetUserNameUseCase(
    @Provided private val authRepository: IIAuthRepository
) {
    fun execute(key: Int): Flow<String> = flow {
        emit(authRepository.getUserNameFor(key))
    }
}