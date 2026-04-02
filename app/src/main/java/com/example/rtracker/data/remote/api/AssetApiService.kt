package com.example.rtracker.data.remote.api

import retrofit2.http.GET
import com.example.rtracker.data.remote.dto.AssetsResponse

interface AssetApiService {
    @GET("v1/assets")
    suspend fun getAssets(): AssetsResponse
}