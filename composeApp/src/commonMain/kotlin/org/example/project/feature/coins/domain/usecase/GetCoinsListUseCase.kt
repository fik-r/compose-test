package org.example.project.feature.coins.domain.usecase

import org.example.project.core.domain.DataError
import org.example.project.core.domain.Result
import org.example.project.core.domain.map
import org.example.project.feature.coins.data.mapper.toCoinModel
import org.example.project.feature.coins.domain.CoinsRemoteDataSource
import org.example.project.feature.coins.domain.model.CoinModel

class GetCoinsListUseCase(private val client: CoinsRemoteDataSource) {
    suspend operator fun invoke(): Result<List<CoinModel>, DataError.Remote> {
        return client.getListOfCoins().map { dto ->
            dto.data?.coins.orEmpty().map { it.toCoinModel() }
        }
    }
}