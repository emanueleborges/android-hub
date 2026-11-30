package com.emanueleborges.androidhub.core.data.repository

import com.emanueleborges.androidhub.core.data.local.UserEntity
import com.emanueleborges.androidhub.core.data.remote.dto.UserDto
import com.emanueleborges.androidhub.core.domain.model.User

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
