package com.example.mobileinterntest.ui.main

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileinterntest.data.model.LocationDetail
import com.example.mobileinterntest.data.repository.LocationRepository
import com.example.mobileinterntest.data.repository.LocationRepositoryImp
import com.example.mobileinterntest.util.Result
import kotlinx.coroutines.launch

class MainViewModel(private val locationRepository: LocationRepository = LocationRepositoryImp()) :
    ViewModel() {
    private val _error = MutableLiveData<String>()
    val error: MutableLiveData<String> = _error
    private val _locations = MutableLiveData<List<LocationDetail>>()
    val locations: MutableLiveData<List<LocationDetail>> = _locations

    fun getLocation(query: String) {
        viewModelScope.launch {
            val result =
                locationRepository.getLocation(key = LocationRepositoryImp.API_KEY, query = query)
            when (result) {
                is Result.Success -> {
                    _locations.value = result.data
                    _error.value = ""
                }

                is Result.Error -> {
                    _locations.value = emptyList()
                    _error.value = result.exception.message
                }
            }

        }

    }
}