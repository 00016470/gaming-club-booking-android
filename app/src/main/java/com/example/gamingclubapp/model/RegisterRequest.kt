package com.example.gamingclubapp.model

data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String,
    val steam_id: String?
)