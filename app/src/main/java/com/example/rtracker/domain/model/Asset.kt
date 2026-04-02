package com.example.rtracker.domain.model

import kotlinx.serialization.Serializable

data class Asset(
    val id: String,
    val identifier: String,
    val name: String
)
