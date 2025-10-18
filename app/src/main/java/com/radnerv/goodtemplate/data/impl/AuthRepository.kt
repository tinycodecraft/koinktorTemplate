package com.radnerv.goodtemplate.data.impl

import com.radnerv.goodtemplate.config.IIAuthRepository
import kotlinx.coroutines.delay


class AuthRepository: IIAuthRepository {
    override suspend fun getUserNameFor(key: Int): String {
        delay(2000)
        return "User $key"
    }
}