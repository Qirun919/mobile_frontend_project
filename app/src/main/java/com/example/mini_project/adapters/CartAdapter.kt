package com.example.miniproject.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.miniproject.R
import com.example.miniproject.data.cart
import com.example.miniproject.models.Game

class CartAdapter(
    private val list: MutableList<Game>,
    private val onUpdate: () -> Unit
) : RecyclerView.Adapter<CartAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img = view.findViewById<ImageView>(R.id.imgGame)
        val name = view.findViewById<TextView>(R.id.txtName)
        val price = view.findViewById<TextView>(R.id.txtPrice)
        val btnDelete = view.findViewById<ImageButton>(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return ViewHolder(view)

    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val game = list[position]

        holder.img.setImageResource(game.image)
        holder.name.text = game.name
        holder.price.text = "RM ${game.price}"

        holder.btnDelete.setOnClickListener {

            cart.selectedGames.removeAt(position)

            notifyItemRemoved(position)
            notifyItemRangeChanged(position, cart.selectedGames.size)

            onUpdate()
        }
    }

    override fun getItemCount(): Int = list.size
}