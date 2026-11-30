package com.emanueleborges.androidhub.presentation.viewmodel

import com.emanueleborges.androidhub.domain.model.User

data class UserUiState(
    val users: List<User> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)
