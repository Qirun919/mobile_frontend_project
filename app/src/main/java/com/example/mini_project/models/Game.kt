package com.example.miniproject.models

data class Game (
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    var category: String,
    val image: Int
)