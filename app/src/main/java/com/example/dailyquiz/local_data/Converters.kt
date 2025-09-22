package com.example.dailyquiz.local_data

import androidx.room.TypeConverter
import com.example.dailyquiz.models.QuizQuestionEntity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {

    private val gson = Gson()

    @TypeConverter
    fun fromQuizList(value: List<QuizQuestionEntity>): String {
        return gson.toJson(value)
    }

    @TypeConverter
    fun toQuizList(value: String): List<QuizQuestionEntity> {
        val listType = object : TypeToken<List<QuizQuestionEntity>>() {}.type
        return gson.fromJson(value, listType)
    }
}