package org.example.project.feature.coins.presentation

data class UICoinListItemModel(
    val id: String = "",
    val name: String = "",
    val symbol: String = "",
    val iconUrl: String = "",
    val formattedPrice: String = "",
    val formattedChange: String = "",
    val isPositive: Boolean = true
)