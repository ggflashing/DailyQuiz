package com.example.dailyquiz.retrofit

import com.example.dailyquiz.models.connect_quiz_model
import com.google.gson.annotations.SerializedName

data class Quiz_respons(
    @SerializedName("response_code")
    val responseCode: Int,

    @SerializedName("results")
    val results: List<connect_quiz_model>
)

