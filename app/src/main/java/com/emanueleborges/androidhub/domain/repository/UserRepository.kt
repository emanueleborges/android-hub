package com.emanueleborges.androidhub.domain.repository

import com.emanueleborges.androidhub.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    /** Fonte única da verdade: emite os usuários salvos no cache local (Room). */
    fun observeUsers(): Flow<List<User>>

    /** Busca os usuários na API do GitHub e atualiza o cache local. */
    suspend fun refreshUsers()
}
