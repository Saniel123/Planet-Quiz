package com.example.planetquiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnLargest = findViewById<Button>(R.id.btnLargestPlanet)
        val btnMoons = findViewById<Button>(R.id.btnMostMoons)
        val btnSide = findViewById<Button>(R.id.btnSpinsSide)

        btnLargest.setOnClickListener { openAnswer("largest") }
        btnMoons.setOnClickListener { openAnswer("moons") }
        btnSide.setOnClickListener { openAnswer("side") }
    }

    private fun openAnswer(type: String) {
        val intent = Intent(this, AnswerActivity::class.java)
        intent.putExtra("QUESTION", type)
        startActivity(intent)
    }
}
