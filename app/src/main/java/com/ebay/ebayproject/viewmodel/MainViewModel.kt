package com.ebay.ebayproject.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ebay.ebayproject.model.EarthquakeInfo
import com.ebay.ebayproject.util.RetrofitClient
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    val earthquakes = MutableLiveData<EarthquakeInfo>()
    val isLoading = MutableLiveData<Boolean>()

    fun loadEarthquakeList(){
        viewModelScope.launch {
            isLoading.value = true
            val result = RetrofitClient.apiService.getEarthquakeList()
            earthquakes.value = result;
            isLoading.value = false
        }
    }

}