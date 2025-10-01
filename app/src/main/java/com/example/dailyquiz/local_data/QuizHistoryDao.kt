package com.example.dailyquiz.local_data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.dailyquiz.models.QuizQuestionEntity

@Dao
interface QuizHistoryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertHistory(history: QuizHistoryEntity)

    @Update
    fun updateHistory(history: QuizHistoryEntity)

    @Query("SELECT * FROM quiz_history WHERE id = :id")
    fun getHistoryById(id: Int): QuizHistoryEntity?

    @Query("SELECT * FROM quiz_history")
    fun getAllHistory(): List<QuizHistoryEntity>

    @Delete
    fun deleteHistory(history: QuizHistoryEntity)


}