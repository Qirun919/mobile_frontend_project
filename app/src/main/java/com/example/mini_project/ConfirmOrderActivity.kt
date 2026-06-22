package com.example.miniproject

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.miniproject.adapters.CartAdapter
import com.example.miniproject.data.cart

class ConfirmOrderActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirm_order)

        val recycler = findViewById<RecyclerView>(R.id.recyclerCart)
        val txtTotal = findViewById<TextView>(R.id.txtTotal)

        val games = cart.selectedGames

        val layoutEmptyCart = findViewById<LinearLayout>(R.id.layoutEmptyCart)
        val btnConfirmOrder = findViewById<Button>(R.id.btnConfirmOrder)

        // show names
        val adapter = CartAdapter(games) {
            txtTotal.text = "Total: RM %.2f".format(cart.total())
            updateEmptyState(games, recycler, layoutEmptyCart, txtTotal, btnConfirmOrder)
        }

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        txtTotal.text = "Total: RM %.2f".format(cart.total())
        updateEmptyState(games, recycler, layoutEmptyCart, txtTotal, btnConfirmOrder)
    }

    private fun updateEmptyState(
        games: List<*>,
        recycler: RecyclerView,
        layoutEmptyCart: LinearLayout,
        txtTotal: TextView,
        btnConfirmOrder: Button
    ) {
        if (games.isEmpty()) {
            recycler.visibility = View.GONE
            layoutEmptyCart.visibility = View.VISIBLE
            txtTotal.visibility = View.GONE
            btnConfirmOrder.isEnabled = false
            btnConfirmOrder.alpha = 0.5f
        } else {
            recycler.visibility = View.VISIBLE
            layoutEmptyCart.visibility = View.GONE
            txtTotal.visibility = View.VISIBLE
            btnConfirmOrder.isEnabled = true
            btnConfirmOrder.alpha = 1.0f
        }
    }
}