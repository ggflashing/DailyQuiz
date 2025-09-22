package com.example.dailyquiz.models

data class QuizQuestionEntity(
    val index: Int,                // позиция вопроса
    val question: String,          // текст вопроса
    val options: List<String>,     // варианты ответов (правильный + неправильные)
    val selectedAnswer: String?,   // что выбрал пользователь
    val correctAnswer: String,
    val totalQuestions: Int// правильный ответ
)
