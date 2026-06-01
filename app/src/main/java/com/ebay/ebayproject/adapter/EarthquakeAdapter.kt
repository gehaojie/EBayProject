package com.ebay.ebayproject.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ebay.ebayproject.R
import com.ebay.ebayproject.databinding.ItemEarthquageBinding
import com.ebay.ebayproject.model.Feature
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class EarthquakeAdapter(private val onItemClick: (Feature) -> Unit) : RecyclerView.Adapter<EarthquakeAdapter.EarthquakeViewHolder>() {

    private var earthquakeList = listOf<Feature>()

    fun submitList(list : List<Feature>){
        earthquakeList = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        p0: ViewGroup,
        p1: Int
    ): EarthquakeViewHolder {
        val binding  = ItemEarthquageBinding.inflate(LayoutInflater.from(p0.context), p0, false)
        return EarthquakeViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: EarthquakeViewHolder,
        position: Int
    ) {
        holder.bind(earthquakeList[position], position)
    }

    override fun getItemCount(): Int {
        return earthquakeList.size
    }


    inner class EarthquakeViewHolder(private val binding: ItemEarthquageBinding) : RecyclerView.ViewHolder(binding.root){
        fun bind(feature: Feature, position: Int){
            binding.apply {
                tvMag.text = feature.properties.mag.toString()
                tvMag.setBackgroundResource(if(feature.properties.mag >= 7.5) R.color.red else R.color.yellow)
                tvPlace.text = feature.properties.place
                tvTime.text = formatTime(feature.properties.time)
                itemEarthquake.setOnClickListener { onItemClick(feature) }
            }
        }
    }

    private fun formatTime(timestamp: Long): String {
        return SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
            .format(Date(timestamp))
    }

}