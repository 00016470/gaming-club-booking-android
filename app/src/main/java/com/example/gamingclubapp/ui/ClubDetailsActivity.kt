package com.example.gamingclubapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.gamingclubapp.R
import com.example.gamingclubapp.network.RetrofitClient
import kotlinx.coroutines.launch

class ClubDetailsActivity : AppCompatActivity() {

    private lateinit var tvClubDetailsName: TextView
    private lateinit var tvClubDetailsDescription: TextView
    private lateinit var tvClubDetailsHours: TextView
    private lateinit var tvClubDetailsComputers: TextView
    private lateinit var btnBookNow: Button

    private var clubId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_club_details)

        tvClubDetailsName = findViewById(R.id.tvClubDetailsName)
        tvClubDetailsDescription = findViewById(R.id.tvClubDetailsDescription)
        tvClubDetailsHours = findViewById(R.id.tvClubDetailsHours)
        tvClubDetailsComputers = findViewById(R.id.tvClubDetailsComputers)
        btnBookNow = findViewById(R.id.btnBookNow)

        clubId = intent.getIntExtra("club_id", -1)

        if (clubId == -1) {
            Toast.makeText(this, "Invalid club ID", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        btnBookNow.setOnClickListener {
            val intent = Intent(this, BookingActivity::class.java)
            intent.putExtra("club_id", clubId)
            startActivity(intent)
        }

        loadClubDetails()
    }

    private fun loadClubDetails() {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.api.getClubById(clubId)

                if (response.isSuccessful && response.body() != null) {
                    val club = response.body()!!

                    tvClubDetailsName.text = club.name
                    tvClubDetailsDescription.text = "Description: ${club.description}"
                    tvClubDetailsHours.text = "Working hours: ${club.working_hours}"
                    tvClubDetailsComputers.text = "Total computers: ${club.total_computers}"
                } else {
                    Toast.makeText(
                        this@ClubDetailsActivity,
                        "Failed to load club details: ${response.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@ClubDetailsActivity,
                    "Error: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}