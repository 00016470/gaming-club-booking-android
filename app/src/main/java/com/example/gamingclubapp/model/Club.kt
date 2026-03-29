package com.example.gamingclubapp.model

data class Club(
    val id: Int,
    val name: String,
    val address: String,
    val description: String,
    val working_hours: String,
    val total_computers: Int
)