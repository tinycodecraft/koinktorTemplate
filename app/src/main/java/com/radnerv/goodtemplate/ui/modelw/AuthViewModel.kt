package com.radnerv.goodtemplate.ui.modelw


import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.radnerv.goodtemplate.config.domain.GetPostsUseCase
import com.radnerv.goodtemplate.config.domain.GetUserNameUseCase
import com.radnerv.goodtemplate.ui.model.UiState
import com.radnerv.goodtemplate.tool.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import org.koin.core.annotation.InjectedParam


class AuthViewModel(
    @InjectedParam userKey:Int,
    private val getUserNameUseCase: GetUserNameUseCase,
    private val getPostsUseCase: GetPostsUseCase


): ViewModel() {
    private val _uiState = MutableStateFlow(UiState(data=""))

    val uiState = _uiState.asStateFlow()

    init {
        getUserName(userKey)
        getPosts()
        _uiState.update { state-> state.copy(isLoading = false) }
    }


    private fun getPosts() = getPostsUseCase.execute()
        .onEach {
            result ->
            when(result) {
                is Result.Loading -> _uiState.update {
                    state ->
                    state.copy(isLoading = true) }
                is Result.Error ->{
                    Log.d("post error","post error: ${result.throwable.message}")
                    _uiState.update {
                        state->
                        state.copy(isLoading = false, error= listOf(state.error,"post error: ${result.throwable.message}").joinToString() )
                    }
                }
                is Result.Success -> {
                    _uiState.update {
                        state ->
                        state.copy(posts = result.value)
                    }
                }
            }

        }
        .catch { error  ->
            _uiState.update {
                    state -> state.copy(isLoading = false, error= listOf(state.error,"post error").joinToString() )
            }
        }
        .onStart {
            _uiState.update { state -> state.copy(isLoading = true) }
        }
        .launchIn(viewModelScope)



    private fun getUserName(key:Int) = getUserNameUseCase.execute(key)
        .onEach {
            result ->
            _uiState.update {
                state -> state.copy(data = result)
            }
        }
        .catch { error->
            _uiState.update {
                state -> state.copy(isLoading = false, error= listOf(state.error,"user name error").joinToString() )
            }
        }
        .onStart {
            _uiState.update { state -> state.copy(isLoading = true) }
        }
        .launchIn(viewModelScope)

}