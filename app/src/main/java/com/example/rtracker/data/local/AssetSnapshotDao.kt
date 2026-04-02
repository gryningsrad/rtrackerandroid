package com.example.rtracker.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AssetSnapshotDao {

    @Query("SELECT * FROM asset_snapshots ORDER BY updatedAt DESC")
    fun observeAll(): Flow<List<AssetSnapshotEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<AssetSnapshotEntity>)

    @Query("DELETE FROM asset_snapshots")
    suspend fun clearAll()
}