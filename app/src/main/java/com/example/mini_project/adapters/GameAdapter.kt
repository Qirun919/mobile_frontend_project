package com.example.miniproject.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.miniproject.R
import com.example.miniproject.models.Game

class GameAdapter(private var gameList: List<Game>) :
    RecyclerView.Adapter<GameAdapter.GameViewHolder>() {

    fun updateList(newList: List<Game>) {
        gameList = newList
        notifyDataSetChanged()
    }

    inner class GameViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val imgGame: ImageView = itemView.findViewById(R.id.imgGame)
        val txtName: TextView = itemView.findViewById(R.id.txtGameName)
        val txtCategory: TextView = itemView.findViewById(R.id.txtCategory)
        val txtDescription: TextView = itemView.findViewById(R.id.txtDescription)
        val txtPrice: TextView = itemView.findViewById(R.id.txtPrice)
        val btnAdd: Button = itemView.findViewById(R.id.btnAdd)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_game, parent, false)
        return GameViewHolder(view)
    }

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {

        val game = gameList[position]

        holder.imgGame.setImageResource(game.image)
        holder.txtName.text = game.name
        holder.txtCategory.text = game.category
        holder.txtDescription.text = game.description
        holder.txtPrice.text = "RM ${game.price}"

        val isOwned = com.example.miniproject.data.UserData.currentUser.ownedGameIds.contains(game.id)
        val inCart = com.example.miniproject.data.cart.selectedGames.contains(game)

        when {
            isOwned -> {
                holder.btnAdd.text = "Owned"
                holder.btnAdd.isEnabled = false
                holder.btnAdd.setBackgroundResource(R.drawable.bg_button_disabled)
            }
            inCart -> {
                holder.btnAdd.text = "Added ✓"
                holder.btnAdd.isEnabled = false
                holder.btnAdd.setBackgroundResource(R.drawable.bg_button_disabled)
            }
            else -> {
                holder.btnAdd.text = "Add"
                holder.btnAdd.isEnabled = true
                holder.btnAdd.setBackgroundResource(R.drawable.bg_button_primary)
            }
        }

        holder.btnAdd.setOnClickListener {
            com.example.miniproject.data.cart.add(game)
            holder.btnAdd.text = "Added ✓"
            holder.btnAdd.isEnabled = false
            holder.btnAdd.setBackgroundResource(R.drawable.bg_button_disabled)
        }
    }

    override fun getItemCount(): Int = gameList.size
}