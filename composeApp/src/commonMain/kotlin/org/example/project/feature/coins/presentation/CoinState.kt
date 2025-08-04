package org.example.project.feature.coins.presentation

import androidx.compose.runtime.Stable
import org.jetbrains.compose.resources.StringResource

@Stable
data class CoinState(
    val error: StringResource? = null,
    val coins: List<UICoinListItemModel> = emptyList(),
    val chartState: UIChartState? = null,
)

@Stable
data class UIChartState(
    val sparkline: List<Double> = emptyList(),
    val isLoading: Boolean = true,
    val coinName: String = "",
)