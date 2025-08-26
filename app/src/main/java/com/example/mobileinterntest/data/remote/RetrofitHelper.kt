package com.example.mobileinterntest.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// https://us1.locationiq.com/v1/search?key=Your_API_Access_Token&q=&format=json&
object RetrofitHelper {
    private const val BASE_URL = "https://us1.locationiq.com/v1/"
    fun getInstance(): Retrofit {
        return Retrofit.Builder().baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()).build()
    }
}