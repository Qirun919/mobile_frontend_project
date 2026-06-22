package com.example.miniproject.data

import com.example.miniproject.models.Game

object cart {

    val selectedGames = mutableListOf<Game>()

    fun add(game: Game) {
        selectedGames.add(game)
    }

    fun remove(game: Game) {
        selectedGames.remove(game)
    }

    fun clear() {
        selectedGames.clear()
    }

    fun total(): Double {
        return selectedGames.sumOf { it.price }
    }
}