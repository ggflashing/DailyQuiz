package com.example.dailyquiz.models

data class QuizQuestionEntity(
    val index: Int,
    val question: String,
    val options: List<String>,
    val selectedAnswer: String?,
    val correctAnswer: String,
    val totalQuestions: Int
)
