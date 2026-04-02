package com.example.rtracker.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class AssetsResponse(
    val assets: List<AssetDto> = emptyList()
)