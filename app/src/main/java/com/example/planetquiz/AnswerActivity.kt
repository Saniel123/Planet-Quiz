package com.example.planetquiz

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AnswerActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_answer)

        val questionType = intent.getStringExtra("QUESTION")
        val questionText = findViewById<TextView>(R.id.questionText)
        val resultText = findViewById<TextView>(R.id.resultText)
        val backButton = findViewById<Button>(R.id.btnBack)

        // All planet buttons
        val planets = mapOf(
            "MERCURY" to findViewById<Button>(R.id.btnMercury),
            "VENUS" to findViewById<Button>(R.id.btnVenus),
            "EARTH" to findViewById<Button>(R.id.btnEarth),
            "MARS" to findViewById<Button>(R.id.btnMars),
            "JUPITER" to findViewById<Button>(R.id.btnJupiter),
            "SATURN" to findViewById<Button>(R.id.btnSaturn),
            "URANUS" to findViewById<Button>(R.id.btnUranus),
            "NEPTUNE" to findViewById<Button>(R.id.btnNeptune)
        )

        var correctAnswer = ""
        var explanation = ""

        // Pick correct answer depending on question
        when (questionType) {
            "largest" -> {
                questionText.text = "What is the largest planet?"
                correctAnswer = "JUPITER"
                explanation = "Jupiter is the largest planet and is 2.5 times the mass of all the other planets put together."
            }
            "moons" -> {
                questionText.text = "Which planet has the most moons?"
                correctAnswer = "SATURN"
                explanation = "Saturn has the most moons, with 82 moons!"
            }
            "side" -> {
                questionText.text = "Which planet spins on its side?"
                correctAnswer = "URANUS"
                explanation = "Uranus spins on its side, with its axis at nearly a right angle to the Sun."
            }
        }

        // Set click behavior for all planets
        for ((name, button) in planets) {
            button.setOnClickListener {
                // Disable all buttons after one click
                for (btn in planets.values) {
                    btn.isEnabled = false
                }

                // Show result
                if (name == correctAnswer) {
                    resultText.text = "✅ Correct!\n\n$explanation"
                } else {
                    resultText.text = "❌ Wrong!\n\nThe correct answer is $correctAnswer.\n\n$explanation"
                }

                // Show back button
                backButton.visibility = Button.VISIBLE
            }
        }

        // Go back to main screen
        backButton.setOnClickListener {
            finish()
        }
    }
}
