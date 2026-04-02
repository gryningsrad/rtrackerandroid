package com.example.rtracker.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class AssetDto(
    val id: String,
    val identifier: String,
    val name: String
)