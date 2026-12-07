package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val categoryButtons = listOf(
            findViewById<LinearLayout>(R.id.categoryGeneral),
            findViewById<LinearLayout>(R.id.categoryScience),
            findViewById<LinearLayout>(R.id.categoryTechnology)
        )
        val categories = QuizData.categories()
        categoryButtons.forEachIndexed { index, card ->
            card.setOnClickListener { startQuiz(categories[index]) }
        }
        findViewById<Button>(R.id.startQuiz).setOnClickListener { startQuiz("General Knowledge") }
    }

    private fun startQuiz(category: String) {
        QuizSession.start(category)
        startActivity(Intent(this, QuestionActivity::class.java))
    }
}
