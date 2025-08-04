package org.example.project.feature.coins.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import org.example.project.core.domain.Result
import org.example.project.core.util.formatFiat
import org.example.project.core.util.formatPercentage
import org.example.project.core.util.toUiText
import org.example.project.feature.coins.domain.usecase.GetCoinPriceHistoryUseCase
import org.example.project.feature.coins.domain.usecase.GetCoinsListUseCase

class CoinsListViewModel(
    private val getCoinsListUseCase: GetCoinsListUseCase,
    private val getCoinPriceHistoryUseCase: GetCoinPriceHistoryUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CoinState())
    val state = _state
        .onStart {
            getAllCoins()
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = CoinState()
        )

    private suspend fun getAllCoins() {
        when (val coinsResponse = getCoinsListUseCase()) {
            is Result.Success -> {
                _state.update {
                    CoinState(
                        coins = coinsResponse.data.map { coinItem ->
                            UICoinListItemModel(
                                id = coinItem.coin.id,
                                name = coinItem.coin.name,
                                iconUrl = coinItem.coin.iconUrl,
                                symbol = coinItem.coin.symbol,
                                formattedPrice = formatFiat(coinItem.price),
                                formattedChange = formatPercentage(coinItem.change),
                                isPositive = coinItem.change >= 0,
                            )
                        }
                    )
                }
            }

            is Result.Error -> {
                _state.update {
                    it.copy(
                        error = coinsResponse.error.toUiText()
                    )
                }
            }
        }
    }

    fun onCoinLongPressed(coinId: String) {
        viewModelScope.launch {
            when (val priceHistoryResponse = getCoinPriceHistoryUseCase(coinId)) {
                is Result.Success -> {
                    _state.update { currentState ->
                        currentState.copy(
                            chartState = UIChartState(
                                sparkline = priceHistoryResponse.data.sortedBy { it.timestamp }.map { it.price },
                                isLoading = false,
                                coinName = _state.value.coins.find { it.id == coinId }?.name.orEmpty()
                            )
                        )
                    }
                }

                is Result.Error -> {
                    _state.update { currentState ->
                        currentState.copy(
                            chartState = UIChartState(
                                sparkline = emptyList(),
                                isLoading = false,
                                coinName = ""
                            )
                        )
                    }
                }
            }
        }
    }

    fun onDismissChart() {
        _state.update { currentState ->
            currentState.copy(
                chartState = null
            )
        }
    }
}