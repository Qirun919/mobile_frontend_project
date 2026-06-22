package com.example.miniproject.data

import com.example.miniproject.models.User

object UserData {

    val userList = listOf(
        User(1, "Soo", listOf(2, 5)),
        User(2, "Rentai", listOf(1, 4)),
        User(3, "Dom", listOf(3, 6))
    )

    var currentUser: User = userList[0]

    fun popularityCount(gameId: Int): Int {
        return userList.count { it.ownedGameIds.contains(gameId) }
    }
}