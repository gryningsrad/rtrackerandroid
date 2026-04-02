package com.example.rtracker.data.remote

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

object ApiProvider {

    private val json = Json {
        ignoreUnknownKeys = true
    }

    fun createSyncApi(baseUrl: String): SyncApi {
        val contentType = "application/json".toMediaType()

        val retrofit = Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()

        return retrofit.create(SyncApi::class.java)
    }
}