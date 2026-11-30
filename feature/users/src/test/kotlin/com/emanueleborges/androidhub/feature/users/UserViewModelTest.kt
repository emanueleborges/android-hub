package com.emanueleborges.androidhub.feature.users

import com.emanueleborges.androidhub.core.domain.model.User
import com.emanueleborges.androidhub.core.domain.repository.UserRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class UserViewModelTest {

    private val dispatcher = StandardTestDispatcher()
    private val cache = MutableStateFlow<List<User>>(emptyList())
    private val repository: UserRepository = mockk {
        every { observeUsers() } returns cache
    }

    private val sampleUsers = listOf(
        User(1, "mojombo", "https://avatars/1", "https://github.com/mojombo"),
        User(2, "defunkt", "https://avatars/2", "https://github.com/defunkt"),
    )

    @Before
    fun setUp() = Dispatchers.setMain(dispatcher)

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `refresh bem-sucedido emite usuarios do cache sem erro`() = runTest(dispatcher) {
        coEvery { repository.refreshUsers() } coAnswers { cache.value = sampleUsers }

        val viewModel = UserViewModel(repository)
        backgroundScope.launch { viewModel.uiState.collect {} }
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals(sampleUsers, state.users)
        assertFalse(state.isLoading)
        assertNull(state.errorMessage)
    }

    @Test
    fun `falha de rede expoe mensagem de erro`() = runTest(dispatcher) {
        coEvery { repository.refreshUsers() } throws IOException("Sem conexão")

        val viewModel = UserViewModel(repository)
        backgroundScope.launch { viewModel.uiState.collect {} }
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals("Sem conexão", state.errorMessage)
        assertFalse(state.isLoading)
    }

    @Test
    fun `falha de rede mantem dados do cache`() = runTest(dispatcher) {
        cache.value = sampleUsers
        coEvery { repository.refreshUsers() } throws IOException("Sem conexão")

        val viewModel = UserViewModel(repository)
        backgroundScope.launch { viewModel.uiState.collect {} }
        advanceUntilIdle()

        assertEquals(sampleUsers, viewModel.uiState.value.users)
        assertEquals("Sem conexão", viewModel.uiState.value.errorMessage)
    }

    @Test
    fun `dismissError limpa a mensagem e retry chama o repositorio novamente`() = runTest(dispatcher) {
        coEvery { repository.refreshUsers() } throws IOException("Sem conexão")

        val viewModel = UserViewModel(repository)
        backgroundScope.launch { viewModel.uiState.collect {} }
        advanceUntilIdle()

        viewModel.dismissError()
        advanceUntilIdle()
        assertNull(viewModel.uiState.value.errorMessage)

        viewModel.refresh()
        advanceUntilIdle()
        coVerify(exactly = 2) { repository.refreshUsers() }
    }
}
