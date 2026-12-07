package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)
        val total = QuizSession.questions.size
        val score = QuizSession.score()
        val wrong = total - score
        val percent = if (total == 0) 0 else score * 100 / total
        findViewById<TextView>(R.id.scoreText).text = "$score / $total"
        findViewById<TextView>(R.id.percentText).text = "($percent%)"
        findViewById<TextView>(R.id.correctText).text = score.toString()
        findViewById<TextView>(R.id.wrongText).text = wrong.toString()
        findViewById<TextView>(R.id.totalText).text = total.toString()

        findViewById<Button>(R.id.restartButton).setOnClickListener {
            QuizSession.start(QuizSession.category)
            startActivity(Intent(this, QuestionActivity::class.java))
            finish()
        }
        findViewById<Button>(R.id.answersButton).setOnClickListener {
            startActivity(Intent(this, AnswersActivity::class.java))
        }
        findViewById<Button>(R.id.homeButton).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP))
            finish()
        }
    }
}
