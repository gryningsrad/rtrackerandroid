package com.example.rtracker.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PullRequestDto(
    val deviceId: String,
    val lastAssetSyncAt: String? = null,
    val lastLookupSyncAt: String? = null,
    val lastInspectionSyncAt: String? = null
)