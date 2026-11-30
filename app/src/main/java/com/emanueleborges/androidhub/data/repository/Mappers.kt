package com.emanueleborges.androidhub.data.repository

import com.emanueleborges.androidhub.data.local.UserEntity
import com.emanueleborges.androidhub.data.remote.dto.UserDto
import com.emanueleborges.androidhub.domain.model.User

fun UserDto.toEntity() = UserEntity(
    id = id,
    login = login,
    avatarUrl = avatarUrl,
    profileUrl = htmlUrl,
)

fun UserEntity.toDomain() = User(
    id = id,
    login = login,
    avatarUrl = avatarUrl,
    profileUrl = profileUrl,
)
