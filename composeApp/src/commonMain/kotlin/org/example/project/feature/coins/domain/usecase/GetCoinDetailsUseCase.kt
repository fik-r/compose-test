package org.example.project.feature.coins.domain.usecase

import org.example.project.core.domain.DataError
import org.example.project.core.domain.Result
import org.example.project.core.domain.map
import org.example.project.feature.coins.data.mapper.toCoinModel
import org.example.project.feature.coins.domain.CoinsRemoteDataSource
import org.example.project.feature.coins.domain.model.CoinModel

class GetCoinDetailsUseCase(private val client: CoinsRemoteDataSource) {
    suspend fun execute(coinId: String): Result<CoinModel, DataError.Remote> {
        return client.getCoinById(coinId).map { dto ->
            dto.data.coin.toCoinModel()
        }
    }
}