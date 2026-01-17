package com.example.attendify.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import com.example.attendify.network.LoginResponse
import com.example.attendify.network.LoginRequest
interface ApiService {

    @POST("api/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>
}
