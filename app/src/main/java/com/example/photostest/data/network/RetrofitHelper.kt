package com.example.photostest.data.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

//This must be injected, for easyness, i will make it a singleton
object RetrofitHelper {

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://api.slingacademy.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
}