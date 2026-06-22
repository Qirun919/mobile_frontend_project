package com.example.miniproject.data

import com.example.miniproject.models.Game
import com.example.miniproject.R

object GameData {

    val dataList: MutableList<Game> = mutableListOf(

        Game(
            1,
            "Cyberpunk 2077",
            "Open-world action RPG",
            89.00,
            "RPG",
            R.drawable.cp2077
        ),

        Game(
            2,
            "Elden Ring",
            "Fantasy RPG adventure",
            159.00,
            "RPG",
            R.drawable.eldenring
        ),

        Game(
            3,
            "Monster Hunter Rise",
            "Hunt monsters with friends",
            129.00,
            "Action",
            R.drawable.mhr
        ),

        Game(
            4,
            "Forza Horizon 6",
            "Open-world racing game",
            119.00,
            "Racing",
            R.drawable.fh6
        ),

        Game(
            5,
            "Resident Evil 9",
            "Survival horror game with intense action and exploration.",
            299.00,
            "Horror",
            R.drawable.re9
         ),

        Game(
            6,
            "Final Fantasy VII Rebirth",
            "Epic JRPG adventure following Cloud and his companions.",
            269.00,
            "JRPG",
            R.drawable.ffvii
        ),

        Game(
            7,
            "DAVE THE DIVER",
            "Dive deep and run a sushi bar",
            89.00,
            "Adventure",
            R.drawable.davethediver
        ),

        Game(
            8,
            "PRAGMATA",
            "Sci-fi action adventure",
            249.00,
            "Adventure",
            R.drawable.pragmata
        ),

        Game(
            9,
            "God of War",
            "Mythological action adventure",
            169.00,
            "Action",
            R.drawable.gow
        ),

        Game(
            10,
            "Black Myth: Wukong",
            "Journey through Chinese mythology",
            239.00,
            "Action RPG",
            R.drawable.bmw
        ),

        Game(
            11,
            "Sekiro",
            "Master the way of the shinobi",
            159.00,
            "Action",
            R.drawable.sekiro
        ),


    )

    fun populateData(): MutableList<Game> = dataList
}