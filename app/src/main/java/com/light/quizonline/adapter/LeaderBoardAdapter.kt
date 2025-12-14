package com.light.quizonline.adapter

import FireBaseClass
import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.light.quizonline.R
import com.light.quizonline.constants.Base
import com.light.quizonline.models.LeaderBoardModel
import com.light.quizonline.models.UserModel
import com.google.android.material.imageview.ShapeableImageView

class LeaderBoardAdapter(private val itemList: List<UserModel?>, private val type:String) :
    RecyclerView.Adapter<LeaderBoardAdapter.ViewHolder>() {
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvRank: TextView = itemView.findViewById(R.id.tvLeaderboardRank)
        val ivImage: ShapeableImageView = itemView.findViewById(R.id.ivLeaderBoardProfilePic)
        val tvName: TextView = itemView.findViewById(R.id.tvLeaderboardName)
        val tvPoints: TextView = itemView.findViewById(R.id.tvLeaderboardScore)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.leader_board_item, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return itemList.size
    }

    @SuppressLint("SetTextI18n")
    // In LeaderBoardAdapter.kt
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        if (position >= 0 && position < itemList.size) { // <-- IMPORTANT CHECK
            val userInfo = itemList[position] // No need for '!!' if you check bounds
            if (userInfo != null) { // Also good to check for null if your list can contain nulls
                holder.tvRank.text = (position + 4).toString() // Review this ranking logic. If list size is 1, rank starts at 4.
                holder.tvName.text = userInfo.name
                holder.tvPoints.text = String.format("%.2f", Base.desiredScore(userInfo, type))
                FireBaseClass().setProfileImage(userInfo.image, holder.ivImage)
            } else {
                // Handle case where userInfo is null for a valid position, if possible
                Log.w("LeaderBoardAdapter", "User info is null at position: $position")
                // Clear views or set defaults
                holder.tvRank.text = ""
                holder.tvName.text = "N/A"
                // ...
            }
        } else {
            // This should ideally not be reached if adapter notifications are correct
            Log.e("LeaderBoardAdapter", "Invalid position: $position, itemList size: ${itemList.size}")
            // Optionally hide the view or set placeholder data
            holder.itemView.visibility = View.GONE // Example
        }
    }

}