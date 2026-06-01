package com.ebay.ebayproject.model

import retrofit2.http.GET

interface ApiService {

    @GET("/fdsnws/event/1/query?format=geojson&starttime=2023-01-01&endtime=2024-01-01&minmagnitude=7")
    suspend fun getEarthquakeList(): EarthquakeInfo

}