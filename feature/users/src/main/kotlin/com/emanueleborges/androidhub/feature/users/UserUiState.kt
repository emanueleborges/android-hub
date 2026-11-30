package com.emanueleborges.androidhub.feature.users

import com.emanueleborges.androidhub.core.domain.model.User

data class UserUiState(
    val users: List<User> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)
