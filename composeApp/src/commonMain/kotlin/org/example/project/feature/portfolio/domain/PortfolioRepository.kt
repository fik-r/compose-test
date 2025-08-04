package org.example.project.feature.portfolio.domain

import kotlinx.coroutines.flow.Flow
import org.example.project.core.domain.DataError
import org.example.project.core.domain.EmptyResult
import org.example.project.core.domain.Result

interface PortfolioRepository {
    suspend fun initializeBalance()
    fun getAllPortfolioCoins(): Flow<Result<List<PortfolioCoinModel>, DataError.Remote>>
    suspend fun getPortfolioCoin(coinId: String): Result<PortfolioCoinModel?, DataError.Remote>
    suspend fun savePortfolioCoin(portfolioCoinModel: PortfolioCoinModel): EmptyResult<DataError.Local>
    suspend fun removeCoinFromPortfolio(coinId: String)
    fun calculateTotalPortfolioValue(): Flow<Result<Double, DataError.Remote>>
    fun totalBalance(): Flow<Result<Double, DataError.Remote>>
    fun cashBalance(): Flow<Double>
    suspend fun updateCashBalance(newBalance: Double)
}