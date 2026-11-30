package com.emanueleborges.androidhub.core.data.remote

import com.emanueleborges.androidhub.core.data.remote.dto.UserDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("users")
    suspend fun getUsers(@Query("per_page") perPage: Int = 50): List<UserDto>

    companion object {
        const val BASE_URL = "https://api.github.com/"
    }
}
