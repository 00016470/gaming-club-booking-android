package com.example.gamingclubapp.ui

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gamingclubapp.R
import com.example.gamingclubapp.model.Booking
import com.example.gamingclubapp.network.RetrofitClient
import kotlinx.coroutines.launch

class MyBookingsActivity : AppCompatActivity() {

    private lateinit var rvMyBookings: RecyclerView
    private lateinit var sharedPreferences: SharedPreferences

    private var userId: Int = -1
    private var clubNamesMap: Map<Int, String> = emptyMap()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_bookings)

        rvMyBookings = findViewById(R.id.rvMyBookings)
        rvMyBookings.layoutManager = LinearLayoutManager(this)

        sharedPreferences = getSharedPreferences("app_prefs", MODE_PRIVATE)
        userId = sharedPreferences.getInt("user_id", -1)

        if (userId == -1) {
            Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        loadBookingsWithClubNames()
    }

    private fun loadBookingsWithClubNames() {
        lifecycleScope.launch {
            try {
                val clubsResponse = RetrofitClient.api.getClubs()
                val bookingsResponse = RetrofitClient.api.getMyBookings(userId)

                if (clubsResponse.isSuccessful && clubsResponse.body() != null &&
                    bookingsResponse.isSuccessful && bookingsResponse.body() != null
                ) {
                    val clubs = clubsResponse.body()!!
                    val bookings = bookingsResponse.body()!!

                    clubNamesMap = clubs.associate { it.id to it.name }

                    showBookings(bookings)
                } else {
                    Toast.makeText(
                        this@MyBookingsActivity,
                        "Failed to load bookings or clubs",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@MyBookingsActivity,
                    "Error: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun showBookings(bookings: List<Booking>) {
        rvMyBookings.adapter = BookingAdapter(bookings, clubNamesMap) { booking ->
            cancelBooking(booking.id)
        }
    }

    private fun cancelBooking(bookingId: Int) {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.api.deleteBooking(bookingId)

                if (response.isSuccessful) {
                    Toast.makeText(
                        this@MyBookingsActivity,
                        "Booking canceled",
                        Toast.LENGTH_SHORT
                    ).show()
                    loadBookingsWithClubNames()
                } else {
                    Toast.makeText(
                        this@MyBookingsActivity,
                        "Failed to cancel booking: ${response.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@MyBookingsActivity,
                    "Error: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}