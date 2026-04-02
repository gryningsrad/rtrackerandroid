package com.example.rtracker.features.assets.presentation

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rtracker.domain.model.Asset
import com.example.rtracker.data.remote.api.AssetApiService
import com.example.rtracker.data.remote.dto.AssetDto
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.example.rtracker.data.remote.mapper.toDomain

class AssetViewModel : ViewModel() {
    var assets by mutableStateOf<List<Asset>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    private val json = Json {
        ignoreUnknownKeys = true
    }

    private val retrofit = Retrofit.Builder()
        .baseUrl("http://10.0.2.2:3000/")
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    private val apiService = retrofit.create(AssetApiService::class.java)

    init {
        fetchAssets()
    }

    private fun fetchAssets() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                val response = apiService.getAssets()
                assets = response.assets.map { it.toDomain() }
                Log.d("AssetViewModel", "Fetched ${assets.size} assets")
            } catch (e: Exception) {
                errorMessage = e.message ?: "Unknown error"
                Log.e("AssetViewModel", "Failed to fetch assets", e)
            } finally {
                isLoading = false
            }
        }
    }
}