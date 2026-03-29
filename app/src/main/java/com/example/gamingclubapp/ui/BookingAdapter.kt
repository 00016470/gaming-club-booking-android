package com.example.gamingclubapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.gamingclubapp.R
import com.example.gamingclubapp.model.Booking

class BookingAdapter(
    private val bookings: List<Booking>,
    private val clubNames: Map<Int, String>,
    private val onCancelClick: (Booking) -> Unit
) : RecyclerView.Adapter<BookingAdapter.BookingViewHolder>() {

    class BookingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvBookingClubId: TextView = itemView.findViewById(R.id.tvBookingClubId)
        val tvBookingDate: TextView = itemView.findViewById(R.id.tvBookingDate)
        val tvBookingTime: TextView = itemView.findViewById(R.id.tvBookingTime)
        val tvBookingStatus: TextView = itemView.findViewById(R.id.tvBookingStatus)
        val btnCancelBooking: Button = itemView.findViewById(R.id.btnCancelBooking)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_booking, parent, false)
        return BookingViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        val booking = bookings[position]
        val clubName = clubNames[booking.club_id] ?: "Unknown Club"

        holder.tvBookingClubId.text = "Club: $clubName"
        holder.tvBookingDate.text = "Date: ${booking.booking_date}"
        holder.tvBookingTime.text = "Time: ${booking.start_time} - ${booking.end_time}"
        holder.tvBookingStatus.text = "Status: ${booking.status}"

        holder.btnCancelBooking.setOnClickListener {
            onCancelClick(booking)
        }
    }

    override fun getItemCount(): Int = bookings.size
}