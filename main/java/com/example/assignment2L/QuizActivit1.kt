package com.example.assignment2L

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class QuizActivit1 : AppCompatActivity() {
    private var index = 0
    private var score = 0
    private lateinit var questionText: TextView
    private lateinit var feedbackText: TextView

    private val questions = arrayOf(
        "The first element in an array is always at index 1",
        "Output will display all the names stored in the array",
        "When you have eye problems you should wear spectacles",
        "When you don't study enough you will fail",
        "You must use a loop to store values in an array"
    )
    private val answers = arrayOf(false, false, true, true, false)
    private val explanations = arrayOf(
        "Myth: Arrays are zero-based. First element is at 0 not 1",
        "Myth: Array name without an index refers to a whole array but won't auto-display all elements",
        "Hack: Eye problems are often fixed by spectacles",
        "Hack: You need to study in order to pass",
        "Myth: Loops are efficient for multiple values, but you can manually do it"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz_activit1)
        
        val mainView = findViewById<android.view.View>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        questionText = findViewById(R.id.questionText)
        feedbackText = findViewById(R.id.feedbackText)
        val hackButton = findViewById<Button>(R.id.hackButton)
        val mythButton = findViewById<Button>(R.id.mythButton)
        val nextButton = findViewById<Button>(R.id.nextButton)

        loadQuestion()

        hackButton.setOnClickListener { checkAnswer(true) }
        mythButton.setOnClickListener { checkAnswer(false) }
        nextButton.setOnClickListener {
            index++
            if (index < questions.size) {
                loadQuestion()
                feedbackText.text = ""
            } else {
                val intent = Intent(this, ScoreActivit1::class.java)
                intent.putExtra("score", score)
                intent.putExtra("total", questions.size)
                startActivity(intent)
                finish()
            }
        }
    }

    private fun loadQuestion() {
        questionText.text = questions[index]
    }

    private fun checkAnswer(userAnswer: Boolean) {
        if (index < answers.size) {
            if (userAnswer == answers[index]) {
                feedbackText.text = "Correct!\n${explanations[index]}"
                score++
            } else {
                feedbackText.text = "Wrong!\n${explanations[index]}"
            }
        }
    }
}