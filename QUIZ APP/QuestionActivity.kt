package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class QuestionActivity : AppCompatActivity() {
    private var index = 0
    private lateinit var questionText: TextView
    private lateinit var progressText: TextView
    private lateinit var percentText: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var options: RadioGroup
    private lateinit var nextButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question)
        questionText = findViewById(R.id.questionText)
        progressText = findViewById(R.id.questionProgress)
        percentText = findViewById(R.id.progressPercent)
        progressBar = findViewById(R.id.progressBar)
        options = findViewById(R.id.optionsGroup)
        nextButton = findViewById(R.id.nextButton)
        findViewById<TextView>(R.id.quizTitle).text = QuizSession.category
        findViewById<TextView>(R.id.backButton).setOnClickListener { finish() }
        showQuestion()
        nextButton.setOnClickListener {
            val checked = options.checkedRadioButtonId
            if (checked == -1) {
                Toast.makeText(this, "Please select an option", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val selected = options.indexOfChild(findViewById(checked))
            QuizSession.answers[index] = selected
            if (index < QuizSession.questions.lastIndex) {
                index++
                showQuestion()
            } else {
                startActivity(Intent(this, ResultActivity::class.java))
                finish()
            }
        }
    }

    private fun showQuestion() {
        val q = QuizSession.questions[index]
        val total = QuizSession.questions.size
        progressText.text = "Question ${index + 1} of $total"
        val percent = ((index + 1) * 100) / total
        percentText.text = "$percent%"
        progressBar.progress = percent
        questionText.text = q.text
        options.removeAllViews()
        q.options.forEachIndexed { i, option ->
            val radio = RadioButton(this).apply {
                id = i + 100
                text = "${'A' + i}.  $option"
                textSize = 16f
                setPadding(8, 18, 8, 18)
                buttonTintList = getColorStateList(R.color.purple)
            }
            options.addView(radio)
        }
        options.clearCheck()
        nextButton.text = if (index == total - 1) "FINISH QUIZ" else "NEXT"
    }
}
