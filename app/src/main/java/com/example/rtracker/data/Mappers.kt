package com.example.rtracker.data

import com.example.rtracker.data.local.AssetSnapshotEntity
import com.example.rtracker.data.remote.dto.AssetSnapshotDto

fun AssetSnapshotDto.toEntity(): AssetSnapshotEntity {
    return AssetSnapshotEntity(
        id = id,
        data = data,
        updatedAt = updatedAt,
        syncedAt = syncedAt,
        syncState = syncState
    )
}

fun AssetSnapshotDto.toEntity(serverTime: String): AssetSnapshotEntity {
    return AssetSnapshotEntity(
        id = id,
        data = data,
        updatedAt = updatedAt,
        syncedAt = serverTime,
        syncState = "synced"
    )
}