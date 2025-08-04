package org.example.project.feature.coins.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CoinPriceHistoryResponseDto(
    val data: CoinPriceHistoryDto? = null
)

@Serializable
data class CoinPriceHistoryDto(
    val history: List<CoinPriceDto>? = null
)

@Serializable
data class CoinPriceDto(
    val price: Double? = null,
    val timestamp: Long? = null
)