package com.example.gamingclubapp.network

import com.example.gamingclubapp.model.Booking
import com.example.gamingclubapp.model.BookingRequest
import com.example.gamingclubapp.model.Club
import com.example.gamingclubapp.model.LoginRequest
import com.example.gamingclubapp.model.LoginResponse
import com.example.gamingclubapp.model.RegisterRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    @POST("users/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @POST("users/register")
    suspend fun register(@Body request: RegisterRequest): Response<Map<String, String>>

    @GET("clubs/")
    suspend fun getClubs(): Response<List<Club>>

    @GET("clubs/{id}")
    suspend fun getClubById(@Path("id") clubId: Int): Response<Club>

    @POST("bookings/")
    suspend fun createBooking(@Body request: BookingRequest): Response<Booking>

    @GET("bookings/my/{user_id}")
    suspend fun getMyBookings(@Path("user_id") userId: Int): Response<List<Booking>>

    @DELETE("bookings/{booking_id}")
    suspend fun deleteBooking(@Path("booking_id") bookingId: Int): Response<Map<String, String>>
}