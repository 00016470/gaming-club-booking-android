package com.example.gamingclubapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.gamingclubapp.R
import com.example.gamingclubapp.model.Club

class ClubAdapter(
    private val clubs: List<Club>,
    private val onItemClick: (Club) -> Unit
) : RecyclerView.Adapter<ClubAdapter.ClubViewHolder>() {

    class ClubViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvClubName: TextView = itemView.findViewById(R.id.tvClubName)
        val tvClubAddress: TextView = itemView.findViewById(R.id.tvClubAddress)
        val tvClubDescription: TextView = itemView.findViewById(R.id.tvClubDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClubViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_club, parent, false)
        return ClubViewHolder(view)
    }

    override fun onBindViewHolder(holder: ClubViewHolder, position: Int) {
        val club = clubs[position]

        holder.tvClubName.text = club.name
        holder.tvClubAddress.text = club.address
        holder.tvClubDescription.text = club.description

        holder.itemView.setOnClickListener {
            onItemClick(club)
        }
    }

    override fun getItemCount(): Int = clubs.size
}