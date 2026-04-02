package com.example.rtracker.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "asset_snapshots")
data class AssetSnapshotEntity(
    @PrimaryKey
    val id: String,
    val data: String,
    val updatedAt: String,
    val syncedAt: String?,
    val syncState: String
)