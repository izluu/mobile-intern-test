package com.example.mobileinterntest.ui.main

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mobileinterntest.data.model.LocationDetail
import com.example.mobileinterntest.databinding.ActivityMainBinding
import com.example.mobileinterntest.ui.main.adapter.LocationAdapter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()
    private lateinit var locationAdapter: LocationAdapter
    private val locations = mutableListOf<LocationDetail>()

    private var searchJob: Job? = null
    private val searchScope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupSearch()
        setupObservers()
    }

    private fun setupRecyclerView() {
        locationAdapter =
            LocationAdapter(this, locations, object : LocationAdapter.onItemClickListener {
                override fun onDirectionsClick(location: LocationDetail) {
                    handleDirectionsClick(location)
                }
            }, "")

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = locationAdapter
        }
    }

    private fun setupSearch() {
        binding.edtSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().trim()

                binding.imgClear.visibility = if (query.isNotEmpty()) View.VISIBLE else View.GONE

                if (query.isNotEmpty()) {
                    showLoading(true)

                    searchJob?.cancel()

                    searchJob = searchScope.launch {
                        delay(1000)
                        searchLocations(query)
                    }
                } else {
                    showLoading(false)
                    clearResults()
                }
            }
        })

        binding.imgClear.setOnClickListener {
            binding.edtSearch.text.clear()
            showLoading(false)
            clearResults()
        }
    }

    private fun setupObservers() {
        viewModel.locations.observe(this) { locations ->
            locationAdapter.updateData(locations)
            showLoading(false)
        }

        viewModel.error.observe(this) { error ->
            if (error.isNotEmpty()) {
                showError(error)
                showLoading(false)
            }
        }
    }

    private fun searchLocations(query: String) {
        // Cập nhật search query trong adapter để highlight
        locationAdapter.updateSearchQuery(query)
        viewModel.getLocation(query)
    }

    private fun showLoading(show: Boolean) {
        binding.animLoading.visibility = if (show) View.VISIBLE else View.GONE
        binding.imgSearch.visibility = if (show) View.INVISIBLE else View.VISIBLE
    }

    private fun clearResults() {
        // Xóa highlight khi clear kết quả
        locationAdapter.updateSearchQuery("")
        locationAdapter.updateData(emptyList())
    }

    private fun showError(error: String) {
        Toast.makeText(this, error, Toast.LENGTH_SHORT).show()
    }


    @SuppressLint("QueryPermissionsNeeded")
    private fun handleDirectionsClick(location: LocationDetail) {
        Log.d("main", "handleDirectionsClick: $location ")
        val uri = "http://maps.google.com/maps?saddr=&daddr=${location.lat},${location.lon}".toUri()
        val mapIntent = Intent(Intent.ACTION_VIEW, uri)
        mapIntent.setPackage("com.google.android.apps.maps")

        if (mapIntent.resolveActivity(packageManager) != null) {
            startActivity(mapIntent)
        } else {
            val webIntent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(webIntent)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        searchScope.cancel()
    }
}