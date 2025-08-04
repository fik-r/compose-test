package org.example.project.feature.coins.data.mapper

import org.example.project.feature.coins.data.remote.dto.CoinItemDto
import org.example.project.feature.coins.data.remote.dto.CoinPriceDto
import org.example.project.feature.coins.domain.model.Coin
import org.example.project.feature.coins.domain.model.CoinModel
import org.example.project.feature.coins.domain.model.PriceModel

fun CoinItemDto?.toCoinModel() = this?.run {
    CoinModel(
        coin = Coin(
            id = uuid.orEmpty(),
            name = name.orEmpty(),
            symbol = symbol.orEmpty(),
            iconUrl = iconUrl.orEmpty(),
        ),
        price = price ?: 0.0,
        change = change ?: 0.0,
    )
} ?: CoinModel()

fun CoinPriceDto?.toPriceModel() = this?.run {
    PriceModel(
        price = price ?: 0.0,
        timestamp = timestamp ?: 0L,
    )
} ?: PriceModel()