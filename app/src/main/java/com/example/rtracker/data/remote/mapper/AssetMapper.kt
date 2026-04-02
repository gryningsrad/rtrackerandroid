package com.example.rtracker.data.remote.mapper

import com.example.rtracker.data.remote.dto.AssetDto
import com.example.rtracker.domain.model.Asset

fun AssetDto.toDomain(): Asset {
    return Asset(
        id = id,
        identifier = identifier,
        name = name
    )
}