package com.example.gamingclubapp.model

data class BookingRequest(
    val user_id: Int,
    val club_id: Int,
    val booking_date: String,
    val start_time: String,
    val end_time: String
)