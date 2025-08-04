package org.example.project.feature.coins.domain.usecase

import org.example.project.core.domain.DataError
import org.example.project.core.domain.Result
import org.example.project.core.domain.map
import org.example.project.feature.coins.data.mapper.toPriceModel
import org.example.project.feature.coins.domain.CoinsRemoteDataSource
import org.example.project.feature.coins.domain.model.PriceModel

class GetCoinPriceHistoryUseCase(private val client: CoinsRemoteDataSource) {
    suspend operator fun invoke(coinId: String): Result<List<PriceModel>, DataError.Remote> {
        return client.getPriceHistory(coinId).map { dto ->
            dto.data?.history.orEmpty().map { it.toPriceModel() }
        }
    }
}