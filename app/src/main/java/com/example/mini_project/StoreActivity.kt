package com.example.miniproject

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.miniproject.adapters.CategoryAdapter
import com.example.miniproject.adapters.GameAdapter
import com.example.miniproject.adapters.PopularGameAdapter
import com.example.miniproject.data.GameData
import com.example.miniproject.data.UserData
import com.example.miniproject.data.cart
import com.example.miniproject.models.Game

class StoreActivity : AppCompatActivity() {

    private lateinit var gameAdapter: GameAdapter
    private lateinit var fullGameList: List<Game>

    private var currentCategory: String = "All"
    private var currentSearch: String = ""

    private lateinit var gameLayoutManager: GridLayoutManager
    private lateinit var recyclerViewPopular: RecyclerView
    private lateinit var txtPopularLabel: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game_list)

        fullGameList = GameData.populateData()
        val categoryList = listOf("All") + fullGameList.map { it.category }.distinct()

        // Popular section: ranked by number of owners
        val popularGames = fullGameList
            .sortedByDescending { UserData.popularityCount(it.id) }
            .take(5)

        recyclerViewPopular = findViewById(R.id.recyclerViewPopular)
        txtPopularLabel = findViewById(R.id.txtPopularLabel)
        recyclerViewPopular.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recyclerViewPopular.adapter = PopularGameAdapter(popularGames) { game ->
            val isOwned = UserData.currentUser.ownedGameIds.contains(game.id)
            val inCart = cart.selectedGames.contains(game)
            when {
                isOwned -> Toast.makeText(this, "You already own this game", Toast.LENGTH_SHORT).show()
                inCart -> Toast.makeText(this, "Already in cart", Toast.LENGTH_SHORT).show()
                else -> {
                    cart.add(game)
                    gameAdapter.notifyDataSetChanged()
                    Toast.makeText(this, "${game.name} added to cart", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // Main game grid (2 columns)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewGames)
        gameLayoutManager = GridLayoutManager(this, 2)
        recyclerView.layoutManager = gameLayoutManager
        gameAdapter = GameAdapter(fullGameList)
        recyclerView.adapter = gameAdapter

        val categoryRecyclerView = findViewById<RecyclerView>(R.id.recyclerViewCategory)
        categoryRecyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        categoryRecyclerView.adapter = CategoryAdapter(categoryList) { category ->
            currentCategory = category
            applyFilters()
        }

        val edtSearch = findViewById<EditText>(R.id.edtSearch)
        edtSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                currentSearch = s.toString()
                applyFilters()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        val btnCheckout = findViewById<Button>(R.id.btnCheckout)
        btnCheckout.setOnClickListener {
            startActivity(Intent(this, ConfirmOrderActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        gameAdapter.notifyDataSetChanged()
    }

    private fun applyFilters() {
        val filtered = fullGameList.filter { game ->
            val matchesCategory = currentCategory == "All" || game.category == currentCategory
            val matchesSearch = game.name.contains(currentSearch, ignoreCase = true)
            matchesCategory && matchesSearch
        }
        gameAdapter.updateList(filtered)

        if (currentSearch.isBlank()) {
            recyclerViewPopular.visibility = android.view.View.VISIBLE
            txtPopularLabel.visibility = android.view.View.VISIBLE
            gameLayoutManager.spanCount = 2
        } else {
            recyclerViewPopular.visibility = android.view.View.GONE
            txtPopularLabel.visibility = android.view.View.GONE
            gameLayoutManager.spanCount = 1
        }
    }
}