package com.example.dailyquiz.retrofit




import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query


interface ServisApi {
    @GET("api.php?amount=5&category=20&difficulty=easy&type=multiple")
    fun getQuestions(): Call<Quiz_respons>

}