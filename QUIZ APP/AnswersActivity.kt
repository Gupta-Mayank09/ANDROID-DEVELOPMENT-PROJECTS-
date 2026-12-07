package com.example.quizapp

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AnswersActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_answers)
        findViewById<TextView>(R.id.answersTitle).text = "${QuizSession.category} - Answers"
        val container = findViewById<LinearLayout>(R.id.answersContainer)
        QuizSession.questions.forEachIndexed { i, q ->
            val chosen = QuizSession.answers[i]
            val result = TextView(this).apply {
                text = buildString {
                    append("${i + 1}. ${q.text}\n")
                    append("Your answer: ${chosen?.let { q.options[it] } ?: "Not answered"}\n")
                    append("Correct answer: ${q.options[q.correctIndex]}\n")
                    append(if (chosen == q.correctIndex) "Correct ✓" else "Incorrect ✗")
                }
                textSize = 15f
                setTextColor(getColor(R.color.text_dark))
                setPadding(16, 16, 16, 16)
                background = getDrawable(R.drawable.card_bg)
            }
            val params = LinearLayout.LayoutParams(-1, -2)
            params.bottomMargin = 12
            container.addView(result, params)
        }
    }
}
