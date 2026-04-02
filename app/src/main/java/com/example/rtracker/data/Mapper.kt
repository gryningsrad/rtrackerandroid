package com.example.rtracker.data

import com.example.rtracker.data.local.AssetSnapshotEntity
import com.example.rtracker.domain.model.AssetPayload
import kotlinx.serialization.json.Json

fun AssetSnapshotEntity.toUiModel(): AssetUiModel {
    val payload = json.decodeFromString<AssetSnapshotPayload>(data)

    return AssetUiModel(
        id = payload.id,
        identifier = payload.identifier,
        name = payload.name,
        locationName = payload.location?.name,
        assetTypeName = payload.assetType?.name,
        conditionName = payload.conditionType?.name
    )
}