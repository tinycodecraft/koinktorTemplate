package com.radnerv.goodtemplate.data.impl

import com.radnerv.goodtemplate.config.IIAuthRepository
import com.radnerv.goodtemplate.config.IIPlaceHolderService
import org.koin.core.annotation.Factory
import org.koin.core.annotation.Module
import org.koin.core.qualifier.named
import org.koin.dsl.module


val datamodule = module {
    factory<IIAuthRepository> { AuthRepository() }
    factory<IIPlaceHolderService> { PlaceHolderService(get(named("placeApi"))) }
}