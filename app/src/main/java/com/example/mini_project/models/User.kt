package com.example.miniproject.models

data class User(
    val id: Int,
    val name: String,
    val ownedGameIds: List<Int>
)