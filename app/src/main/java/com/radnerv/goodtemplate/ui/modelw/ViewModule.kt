package com.radnerv.goodtemplate.ui.modelw

import androidx.lifecycle.viewmodel.compose.viewModel
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewmodule = module {
    viewModel { params-> AuthViewModel(params.get(0),get(), getPostsUseCase = get()) }
}