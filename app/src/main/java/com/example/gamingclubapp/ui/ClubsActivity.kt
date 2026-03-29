package com.example.gamingclubapp.ui

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gamingclubapp.R
import com.example.gamingclubapp.model.Club
import com.example.gamingclubapp.network.RetrofitClient
import kotlinx.coroutines.launch

class ClubsActivity : AppCompatActivity() {

    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var rvClubs: RecyclerView
    private lateinit var btnMyBookings: Button
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clubs)

        sharedPreferences = getSharedPreferences("app_prefs", MODE_PRIVATE)

        rvClubs = findViewById(R.id.rvClubs)
        btnMyBookings = findViewById(R.id.btnMyBookings)
        btnLogout = findViewById(R.id.btnLogout)

        rvClubs.layoutManager = LinearLayoutManager(this)

        btnMyBookings.setOnClickListener {
            startActivity(Intent(this, MyBookingsActivity::class.java))
        }

        btnLogout.setOnClickListener {
            sharedPreferences.edit().clear().apply()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        loadClubs()
    }

    private fun loadClubs() {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.api.getClubs()

                if (response.isSuccessful && response.body() != null) {
                    val clubs = response.body()!!
                    showClubs(clubs)
                } else {
                    Toast.makeText(
                        this@ClubsActivity,
                        "Failed to load clubs: ${response.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@ClubsActivity,
                    "Error: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun showClubs(clubs: List<Club>) {
        val adapter = ClubAdapter(clubs) { selectedClub ->
            val intent = Intent(this, ClubDetailsActivity::class.java)
            intent.putExtra("club_id", selectedClub.id)
            startActivity(intent)
        }

        rvClubs.adapter = adapter
    }
}