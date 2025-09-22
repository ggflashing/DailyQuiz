package com.example.dailyquiz.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.dailyquiz.models.connect_quiz_model
import com.example.dailyquiz.repository.Quiz_Repository

class StartViewModel : ViewModel() {


    private val quizRepository: Quiz_Repository = Quiz_Repository()


    val quizLiveData: LiveData<List<connect_quiz_model>?> = quizRepository.getQuestions()


    fun getResponsLiveData(): LiveData<List<connect_quiz_model>?> {
        return quizLiveData
    }
}

