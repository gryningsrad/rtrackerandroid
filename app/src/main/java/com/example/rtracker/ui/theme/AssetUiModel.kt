package com.example.rtracker.ui

data class AssetUiModel(
    val id: String,
    val identifier: String,
    val name: String,
    val locationName: String?,
    val assetTypeName: String?,
    val conditionName: String?
)