package com.ebay.ebayproject.activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.ebay.ebayproject.adapter.EarthquakeAdapter
import com.ebay.ebayproject.databinding.ActivityMainBinding
import com.ebay.ebayproject.viewmodel.MainViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel
    private lateinit var adapter: EarthquakeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 使用ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 初始化ViewModel
        viewModel = MainViewModel()

        // 设置RecyclerView
        setupRecyclerView()

        // 观察数据变化
        observeData()

        // 加载数据
        viewModel.loadEarthquakeList()
    }

    private fun setupRecyclerView() {
        adapter = EarthquakeAdapter { feature ->
            val intent = Intent(this@MainActivity, WebActivity::class.java)
                .apply {
                    putExtra("lng", feature.geometry.coordinates[0].toString())
                    putExtra("lat", feature.geometry.coordinates[1].toString())
                }
            startActivity(intent)
        }

        binding.rvEarthquake.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }
    }

    private fun observeData() {
        viewModel.earthquakes.observe(this) { earthquakes ->
            val earthquakeList = earthquakes.features
            adapter.submitList(earthquakeList)

        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.pb.visibility = if (isLoading) View.VISIBLE else View.GONE
            binding.tvTip.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
    }

}