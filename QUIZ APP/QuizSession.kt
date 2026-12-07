package com.example.quizapp

object QuizSession {
    var category: String = "General Knowledge"
    var questions: List<Question> = emptyList()
    val answers = mutableMapOf<Int, Int>()
    fun start(selectedCategory: String) {
        category = selectedCategory
        questions = QuizData.questions(selectedCategory)
        answers.clear()
    }
    fun score(): Int = questions.indices.count { answers[it] == questions[it].correctIndex }
}
