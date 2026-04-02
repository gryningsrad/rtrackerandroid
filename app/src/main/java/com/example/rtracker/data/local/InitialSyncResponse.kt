package com.example.rtracker.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class InitialSyncResponse(
    val assets: List<AssetSnapshotDto> = emptyList()
)

@Serializable
data class AssetSnapshotDto(
    val id: String,
    val data: String,
    val updatedAt: String,
    val syncedAt: String? = null,
    val syncState: String = "synced"
)