package com.emanueleborges.androidhub.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.emanueleborges.androidhub.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class UserViewModel @Inject constructor(
    private val repository: UserRepository,
) : ViewModel() {

    private data class RefreshState(val isLoading: Boolean = false, val error: String? = null)

    private val refreshState = MutableStateFlow(RefreshState())

    val uiState: StateFlow<UserUiState> =
        combine(repository.observeUsers(), refreshState) { users, refresh ->
            UserUiState(
                users = users,
                isLoading = refresh.isLoading,
                errorMessage = refresh.error,
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = UserUiState(isLoading = true),
        )

    init {
        refresh()
    }

    fun refresh() {
        if (refreshState.value.isLoading) return
        viewModelScope.launch {
            refreshState.value = RefreshState(isLoading = true)
            try {
                repository.refreshUsers()
                refreshState.value = RefreshState()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                refreshState.value = RefreshState(error = e.message ?: "Erro desconhecido")
            }
        }
    }

    fun dismissError() {
        refreshState.update { it.copy(error = null) }
    }
}
