package com.example.mobileinterntest.data.repository

import com.example.mobileinterntest.data.model.LocationDetail
import com.example.mobileinterntest.data.remote.LocationApi
import com.example.mobileinterntest.util.Result
import com.example.mobileinterntest.data.remote.RetrofitHelper
class LocationRepositoryImp: LocationRepository {
    override suspend fun getLocation(key: String,query: String): Result<List<LocationDetail>?> {
        val response = RetrofitHelper.getInstance().create(LocationApi::class.java).getLocation(key = API_KEY, query)
        return if (response.isSuccessful) {
            Result.Success(response.body())
        } else {
            Result.Error(Exception(response.errorBody()?.string()))
        }
    }

    companion object {
        const val API_KEY = "pk.9bf0773b6160a852c61de9f98e84e1b7"
    }

}