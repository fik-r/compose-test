package org.example.project.feature.coins.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CoinsResponseDto(
    val data: CoinsListDto? = null
)

@Serializable
data class CoinsListDto(
    val coins: List<CoinItemDto>? = null
)

@Serializable
data class CoinItemDto(
    val uuid: String? = null,
    val symbol: String? = null,
    val name: String? = null,
    val iconUrl: String? = null,
    val price: Double? = null,
    val rank: Int? = null,
    val change: Double? = null,
)