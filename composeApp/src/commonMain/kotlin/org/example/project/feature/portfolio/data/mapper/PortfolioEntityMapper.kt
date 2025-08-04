package org.example.project.feature.portfolio.data.mapper

import kotlinx.datetime.Clock
import org.example.project.feature.coins.domain.model.Coin
import org.example.project.feature.portfolio.data.local.PortfolioCoinEntity
import org.example.project.feature.portfolio.domain.PortfolioCoinModel

fun PortfolioCoinEntity.toPortfolioCoinModel(currentPrice: Double): PortfolioCoinModel =
    PortfolioCoinModel(
        coin = Coin(
            id = coinId,
            name = name,
            symbol = symbol,
            iconUrl = iconUrl
        ),
        performancePercent = ((currentPrice - averagePurchasePrice) / averagePurchasePrice) * 100,
        averagePurchasePrice = averagePurchasePrice,
        ownedAmountInUnit = amountOwned,
        ownedAmountInFiat = amountOwned * currentPrice
    )

fun PortfolioCoinModel.toPortfolioCoinEntity(): PortfolioCoinEntity =
    PortfolioCoinEntity(
        coinId = coin.id,
        name = coin.name,
        symbol = coin.symbol,
        iconUrl = coin.iconUrl,
        averagePurchasePrice = averagePurchasePrice,
        amountOwned = ownedAmountInUnit,
        timestamp = Clock.System.now().toEpochMilliseconds()
    )