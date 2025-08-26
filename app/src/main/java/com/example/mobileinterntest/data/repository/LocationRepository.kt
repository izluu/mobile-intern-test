package com.example.mobileinterntest.data.repository

import com.example.mobileinterntest.data.model.LocationDetail
import com.example.mobileinterntest.util.Result

interface LocationRepository {
    suspend fun getLocation(key: String,query: String): Result<List<LocationDetail>?>
}