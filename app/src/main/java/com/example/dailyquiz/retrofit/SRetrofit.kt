package com.example.dailyquiz.retrofit

import com.example.dailyquiz.ConstantApi
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object SRetrofit {

    val logging = HttpLoggingInterceptor()
    val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .addInterceptor(logging)
        .build()

    private val retrofitInstance: Retrofit = Retrofit.Builder()
        .baseUrl(ConstantApi.BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .client(okHttpClient)
        .build()

    val retrofitService: ServisApi by lazy {
        retrofitInstance.create(ServisApi::class.java)
    }
}

