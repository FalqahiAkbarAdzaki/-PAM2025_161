package com.example.attendify.network

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String
)
