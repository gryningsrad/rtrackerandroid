package com.example.rtracker.data

import androidx.room.withTransaction
import com.example.rtracker.data.local.AppDatabase
import com.example.rtracker.data.local.AssetSnapshotEntity
import com.example.rtracker.data.remote.SyncApi
import com.example.rtracker.data.remote.dto.PullRequestDto
import kotlinx.coroutines.flow.Flow

class AssetSnapshotRepository(
    private val api: SyncApi,
    private val db: AppDatabase
) {
    fun observeAll(): Flow<List<AssetSnapshotEntity>> {
        return db.assetSnapshotDao().observeAll()
    }

    suspend fun runInitialSync(deviceId: String) {
        val response = api.pull(
            PullRequestDto(
                deviceId = deviceId,
                lastAssetSyncAt = null,
                lastLookupSyncAt = null,
                lastInspectionSyncAt = null
            )
        )

        db.withTransaction {
            db.assetSnapshotDao().clearAll()
            db.assetSnapshotDao().insertAll(
                response.assetSnapshots.map { it.toEntity(response.serverTime) }
            )
        }
    }
}