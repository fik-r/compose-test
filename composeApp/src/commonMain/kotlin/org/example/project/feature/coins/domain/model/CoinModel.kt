package org.example.project.feature.coins.domain.model

data class CoinModel(
    val coin: Coin = Coin(),
    val price: Double = 0.0,
    val change: Double = 0.0,
)