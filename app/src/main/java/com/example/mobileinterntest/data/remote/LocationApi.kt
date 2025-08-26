package com.example.mobileinterntest.data.remote

import com.example.mobileinterntest.data.model.LocationDetail
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface LocationApi {
    @GET("search")
    suspend fun getLocation(
        @Query("key") key: String,
        @Query("q") q: String,
        @Query("format") format: String = "json"
    ): Response<List<LocationDetail>>
}