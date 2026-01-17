package com.example.attendify.repository

import com.example.attendify.network.LoginRequest
import com.example.attendify.network.LoginResponse
import com.example.attendify.network.RetrofitClient
import retrofit2.Response

class AuthRepository {

    private val api = RetrofitClient.apiService

    suspend fun login(email: String, password: String): Response<LoginResponse> {
        return api.login(LoginRequest(email, password))
    }

}

