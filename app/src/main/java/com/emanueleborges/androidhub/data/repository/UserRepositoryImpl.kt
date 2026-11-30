package com.emanueleborges.androidhub.data.repository

import com.emanueleborges.androidhub.data.local.UserDao
import com.emanueleborges.androidhub.data.remote.ApiService
import com.emanueleborges.androidhub.domain.model.User
import com.emanueleborges.androidhub.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val api: ApiService,
    private val dao: UserDao,
) : UserRepository {

    override fun observeUsers(): Flow<List<User>> =
        dao.observeAll().map { entities -> entities.map { it.toDomain() } }

    override suspend fun refreshUsers() {
        val remote = api.getUsers()
        dao.replaceAll(remote.map { it.toEntity() })
    }
}
