package com.example.rtracker.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class AssetSnapshotPayload(
    val id: String,
    val identifier: String,
    val name: String,
    val location: LocationPayload? = null,
    val qrCode: String? = null,
    val rfidTag: String? = null,
    val version: Int = 0,
    val updatedAt: String,
    val scrapped: Boolean = false,
    val assetType: AssetTypePayload? = null,
    val conditionType: ConditionTypePayload? = null
)

@Serializable
data class LocationPayload(
    val id: String? = null,
    val identifier: String? = null,
    val name: String? = null
)

@Serializable
data class AssetTypePayload(
    val id: String,
    val name: String
)

@Serializable
data class ConditionTypePayload(
    val id: String,
    val name: String
)