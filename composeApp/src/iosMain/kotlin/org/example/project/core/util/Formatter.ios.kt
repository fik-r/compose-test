package org.example.project.core.util

import platform.Foundation.NSNumber
import platform.Foundation.NSNumberFormatter
import platform.Foundation.NSNumberFormatterDecimalStyle

actual fun formatFiat(amount: Double, showDecimals: Boolean): String {
    val numberFormatter = NSNumberFormatter()
    numberFormatter.apply {
        numberStyle = NSNumberFormatterDecimalStyle
        when {
            showDecimals.not() -> {
                minimumFractionDigits = 0.toULong()
                maximumFractionDigits = 0.toULong()
            }

            amount >= 0.01 -> {
                minimumFractionDigits = 2.toULong()
                maximumFractionDigits = 2.toULong()
            }

            else -> {
                minimumFractionDigits = 8.toULong()
                maximumFractionDigits = 8.toULong()
            }
        }
    }
    val formattedAmount = numberFormatter.stringFromNumber(NSNumber(amount)) ?: "0.00"
    return "$ $formattedAmount"
}

actual fun formatCoinUnit(amount: Double, symbol: String): String {
    val numberFormatter = NSNumberFormatter()
    numberFormatter.apply {
        numberStyle = NSNumberFormatterDecimalStyle
        minimumFractionDigits = 8.toULong()
        maximumFractionDigits = 8.toULong()
    }

    return numberFormatter.stringFromNumber(NSNumber(amount)) + " $symbol"
}

actual fun formatPercentage(amount: Double): String {
    val numberFormatter = NSNumberFormatter()
    numberFormatter.apply {
        numberStyle = NSNumberFormatterDecimalStyle
        minimumFractionDigits = 2.toULong()
        maximumFractionDigits = 2.toULong()
    }

    val prefix = if (amount < 0) "-" else "+"
    return prefix + numberFormatter.stringFromNumber(NSNumber(amount)) + " %"
}