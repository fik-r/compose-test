package org.example.project.feature.portfolio.domain

import org.example.project.feature.coins.domain.model.Coin

data class PortfolioCoinModel(
    val coin: Coin = Coin(),
    val performancePercent: Double = 0.0,
    val averagePurchasePrice: Double = 0.0,
    val ownedAmountInUnit: Double = 0.0,
    val ownedAmountInFiat: Double = 0.0
)