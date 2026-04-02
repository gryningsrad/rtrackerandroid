package com.example.rtracker.data.remote.dto

class SyncDtos {
}package com.example.rtracker.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PullResponseDto(
    val serverTime: String,
    val assetSnapshots: List<AssetSnapshotDto> = emptyList()
)

@Serializable
data class AssetSnapshotDto(
    val id: String,
    val data: String,
    val updatedAt: String
)