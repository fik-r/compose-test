package org.example.project.feature.coins.data.remote.impl

import io.ktor.client.*
import io.ktor.client.request.*
import org.example.project.core.domain.DataError
import org.example.project.core.domain.Result
import org.example.project.core.network.safeCall
import org.example.project.feature.coins.data.remote.dto.CoinDetailsResponseDto
import org.example.project.feature.coins.data.remote.dto.CoinPriceHistoryResponseDto
import org.example.project.feature.coins.data.remote.dto.CoinsResponseDto
import org.example.project.feature.coins.domain.CoinsRemoteDataSource

private const val BASE_URL = "https://api.coinranking.com/v2"

class KtorCoinsRemoteDataSource(
    private val httpClient: HttpClient
) : CoinsRemoteDataSource {

    override suspend fun getListOfCoins(): Result<CoinsResponseDto, DataError.Remote> {
        return safeCall {
            httpClient.get("$BASE_URL/coins")
        }
    }

    override suspend fun getPriceHistory(coinId: String): Result<CoinPriceHistoryResponseDto, DataError.Remote> {
        return safeCall {
            httpClient.get("$BASE_URL/coin/$coinId/history")
        }
    }

    override suspend fun getCoinById(coinId: String): Result<CoinDetailsResponseDto, DataError.Remote> {
        return safeCall {
            httpClient.get("$BASE_URL/coin/$coinId")
        }
    }
}