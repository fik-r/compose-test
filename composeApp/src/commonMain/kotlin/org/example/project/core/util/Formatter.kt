package org.example.project.core.util

expect fun formatFiat(amount: Double, showDecimals: Boolean = true): String
expect fun formatCoinUnit(amount: Double, symbol: String): String
expect fun formatPercentage(amount: Double): String