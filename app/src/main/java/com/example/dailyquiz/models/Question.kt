package com.example.dailyquiz.models

data class Question(

    val questionText: String,
    val options: List<String>,
    val correctAnswer: String
)
