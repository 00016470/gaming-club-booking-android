package com.example.gamingclubapp.ui

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.gamingclubapp.R
import com.example.gamingclubapp.model.BookingRequest
import com.example.gamingclubapp.network.RetrofitClient
import kotlinx.coroutines.launch

class BookingActivity : AppCompatActivity() {

    private lateinit var etBookingDate: EditText
    private lateinit var etStartTime: EditText
    private lateinit var etEndTime: EditText
    private lateinit var btnCreateBooking: Button
    private lateinit var sharedPreferences: SharedPreferences

    private var clubId: Int = -1
    private var userId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        etBookingDate = findViewById(R.id.etBookingDate)
        etStartTime = findViewById(R.id.etStartTime)
        etEndTime = findViewById(R.id.etEndTime)
        btnCreateBooking = findViewById(R.id.btnCreateBooking)

        sharedPreferences = getSharedPreferences("app_prefs", MODE_PRIVATE)

        clubId = intent.getIntExtra("club_id", -1)
        userId = sharedPreferences.getInt("user_id", -1)

        if (clubId == -1 || userId == -1) {
            Toast.makeText(this, "Invalid booking data", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        btnCreateBooking.setOnClickListener {
            createBooking()
        }
    }

    private fun createBooking() {
        val bookingDate = etBookingDate.text.toString().trim()
        val startTime = etStartTime.text.toString().trim()
        val endTime = etEndTime.text.toString().trim()

        if (bookingDate.isEmpty() || startTime.isEmpty() || endTime.isEmpty()) {
            Toast.makeText(this, "Fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.api.createBooking(
                    BookingRequest(
                        user_id = userId,
                        club_id = clubId,
                        booking_date = bookingDate,
                        start_time = startTime,
                        end_time = endTime
                    )
                )

                if (response.isSuccessful) {
                    Toast.makeText(
                        this@BookingActivity,
                        "Booking created successfully",
                        Toast.LENGTH_LONG
                    ).show()
                    finish()
                } else {
                    Toast.makeText(
                        this@BookingActivity,
                        "Booking failed: ${response.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@BookingActivity,
                    "Error: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}