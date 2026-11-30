package com.emanueleborges.androidhub.core.domain.model

data class User(
    val id: Long,
    val login: String,
    val avatarUrl: String,
    val profileUrl: String,
)
