package com.emanueleborges.androidhub.core.data.repository

import com.emanueleborges.androidhub.core.data.local.UserDao
import com.emanueleborges.androidhub.core.data.local.UserEntity
import com.emanueleborges.androidhub.core.data.remote.ApiService
import com.emanueleborges.androidhub.core.data.remote.dto.UserDto
import com.emanueleborges.androidhub.core.domain.model.User
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class UserRepositoryImplTest {

    private val api: ApiService = mockk()
    private val dao: UserDao = mockk()
    private val repository = UserRepositoryImpl(api, dao)

    @Test
    fun `refreshUsers mapeia DTOs da API e salva no Room`() = runTest {
        coEvery { api.getUsers(any()) } returns listOf(
            UserDto(1, "mojombo", "https://avatars/1", "https://github.com/mojombo"),
        )
        coEvery { dao.replaceAll(any()) } just runs

        repository.refreshUsers()

        coVerify {
            dao.replaceAll(
                listOf(UserEntity(1, "mojombo", "https://avatars/1", "https://github.com/mojombo"))
            )
        }
    }

    @Test
    fun `observeUsers converte entidades em modelos de dominio`() = runTest {
        every { dao.observeAll() } returns flowOf(
            listOf(UserEntity(2, "defunkt", "https://avatars/2", "https://github.com/defunkt"))
        )

        val users = repository.observeUsers().first()

        assertEquals(
            listOf(User(2, "defunkt", "https://avatars/2", "https://github.com/defunkt")),
            users,
        )
    }
}
