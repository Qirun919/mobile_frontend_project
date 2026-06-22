package com.example.miniproject

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.miniproject.data.UserData

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtLoginName = findViewById<EditText>(R.id.edtLoginName)
        val btnStartOrdering = findViewById<Button>(R.id.btnStartOrdering)

        btnStartOrdering.setOnClickListener {
            val name = edtLoginName.text.toString().trim()

            val matchedUser = UserData.userList.find {
                it.name.equals(name, ignoreCase = true)
            }

            if (matchedUser != null) {
                UserData.currentUser = matchedUser
                startActivity(Intent(this, StoreActivity::class.java))
            } else {
                Toast.makeText(this, "No account found with that name", Toast.LENGTH_SHORT).show()
            }
        }
    }
}