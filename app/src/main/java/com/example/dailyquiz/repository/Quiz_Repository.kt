package com.example.dailyquiz.repository

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.dailyquiz.models.connect_quiz_model
import com.example.dailyquiz.retrofit.Quiz_respons
import com.example.dailyquiz.retrofit.SRetrofit
import com.example.dailyquiz.retrofit.ServisApi
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class Quiz_Repository {

    companion object{
        private lateinit var apiservice: ServisApi

        init {
            try {
                apiservice = SRetrofit.retrofitService

            }catch (e:Exception){
                Log.e("TAG", "Error" + e.localizedMessage)
            }

        }


    }

    private val data: MutableLiveData<List<connect_quiz_model>?> = MutableLiveData<List<connect_quiz_model>?>()

    fun getQuestions(): LiveData<List<connect_quiz_model>?> {
        apiservice.getQuestions().enqueue(object : Callback<Quiz_respons> {
            override fun onResponse(call: Call<Quiz_respons>, response: Response<Quiz_respons>) {
                if (response.isSuccessful) {
                    data.postValue(response.body()?.results)

                } else {
                    data.postValue(null)
                }
            }

            override fun onFailure(call: Call<Quiz_respons>, t: Throwable) {
                data.postValue(null)
            }
        })
        return data
    }
}
