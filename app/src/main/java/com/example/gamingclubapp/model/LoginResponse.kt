package com.example.gamingclubapp.model

data class LoginResponse(
    val message: String,
    val user_id: Int,
    val username: String,
    val email: String
)