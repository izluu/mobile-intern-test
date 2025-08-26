package com.example.mobileinterntest.ui.main.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Typeface
import android.text.SpannableString
import android.text.Spanned
import android.text.style.StyleSpan
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mobileinterntest.data.model.LocationDetail
import com.example.mobileinterntest.databinding.ItemLocationBinding

class LocationAdapter(
    private val context: Context,
    private var locations: MutableList<LocationDetail>,
    private val listener: onItemClickListener,
    private var searchQuery: String = ""
) :
    RecyclerView.Adapter<LocationAdapter.LocationViewHolder>() {

    inner class LocationViewHolder(private val binding: ItemLocationBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(location: LocationDetail) {
            binding.tvLocation.text = makeTextBold(location.displayName, searchQuery)

            binding.btnDirections.setOnClickListener {
                listener.onDirectionsClick(location)
            }
        }

    }

    interface onItemClickListener {
        fun onDirectionsClick(location: LocationDetail)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LocationViewHolder {
        return LocationViewHolder(
            ItemLocationBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
        )
    }

    override fun getItemCount(): Int {
        return locations.size
    }

    override fun onBindViewHolder(holder: LocationViewHolder, position: Int) {
        val location = locations[position]
        holder.bind(location)
    }


    private fun makeTextBold(fullText: String, searchQuery: String): SpannableString {
        val spannableString = SpannableString(fullText)
        val query = searchQuery.trim().lowercase()

        if (query.isEmpty()) {
            return spannableString
        }
        
        val fullTextLower = fullText.lowercase()
        var startIndex = 0
        
        while (startIndex < fullTextLower.length) {
            val index = fullTextLower.indexOf(query, startIndex)
            if (index == -1) break

            spannableString.setSpan(
                StyleSpan(Typeface.BOLD),
                index, 
                index + query.length, 
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            
            startIndex = index + 1
        }
        
        return spannableString
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updateSearchQuery(query: String) {
        searchQuery = query
        notifyDataSetChanged()
    }
    
    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newLocations: List<LocationDetail>) {
        locations.clear()
        locations.addAll(newLocations)
        notifyDataSetChanged()
    }
}