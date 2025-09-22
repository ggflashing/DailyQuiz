package com.example.dailyquiz.local_data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.dailyquiz.models.QuizQuestionEntity

@Entity(tableName = "quiz_history")
data class QuizHistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val totalQuestions: Int,
    val day: Int,
    val monthName: String,
    val time: String,
    val questions: List<QuizQuestionEntity>




    //  val Heading_result_analysis: String,
    //  val SubTitle_result_analysis: String,

    //   val questionNumber: Int,
    //  val questionText: String,
    //  val options: List<String>,
    //  val selectedOptionIndex: Int,
    //  val correctOptionIndex: Int


)
