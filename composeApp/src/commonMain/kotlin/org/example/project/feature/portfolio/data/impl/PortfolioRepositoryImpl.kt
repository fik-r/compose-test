package org.example.project.feature.portfolio.data.impl

import androidx.sqlite.SQLiteException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import org.example.project.core.domain.*
import org.example.project.feature.coins.domain.CoinsRemoteDataSource
import org.example.project.feature.portfolio.data.local.PortfolioDao
import org.example.project.feature.portfolio.data.local.UserBalanceDao
import org.example.project.feature.portfolio.data.local.UserBalanceEntity
import org.example.project.feature.portfolio.data.mapper.toPortfolioCoinEntity
import org.example.project.feature.portfolio.data.mapper.toPortfolioCoinModel
import org.example.project.feature.portfolio.domain.PortfolioCoinModel
import org.example.project.feature.portfolio.domain.PortfolioRepository

class PortfolioRepositoryImpl(
    private val portfolioDao: PortfolioDao,
    private val userBalanceDao: UserBalanceDao,
    private val coinsRemoteDataSource: CoinsRemoteDataSource
) : PortfolioRepository {
    override suspend fun initializeBalance() {
        val currentBalance = userBalanceDao.getCashBalance()
        currentBalance?.let {
            userBalanceDao.insertBalance(
                UserBalanceEntity(
                    cashBalance = 10000.0 // Default initial balance
                )
            )
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun getAllPortfolioCoins(): Flow<Result<List<PortfolioCoinModel>, DataError.Remote>> {
        return portfolioDao.getAllOwnedCoins().flatMapLatest { portfolioCoinsEntities ->
            if (portfolioCoinsEntities.isEmpty()) {
                flow {
                    emit(Result.Success(emptyList<PortfolioCoinModel>()))
                }
            } else {
                flow {
                    coinsRemoteDataSource.getListOfCoins()
                        .onError {
                            emit(Result.Error(it))
                        }.onSuccess { coinsDto ->
                            val portfolioCoins = portfolioCoinsEntities.mapNotNull { portfolioCoinsEntity ->
                                val coin = coinsDto.data?.coins?.find { it.uuid == portfolioCoinsEntity.coinId }
                                coin?.let {
                                    portfolioCoinsEntity.toPortfolioCoinModel(it.price ?: 0.0)
                                }
                            }
                            emit(Result.Success(portfolioCoins))
                        }
                }
            }
        }.catch {
            emit(Result.Error(DataError.Remote.UNKNOWN))
        }
    }

    override suspend fun getPortfolioCoin(coinId: String): Result<PortfolioCoinModel?, DataError.Remote> {
        coinsRemoteDataSource.getCoinById(coinId)
            .onError {
                return Result.Error(it)
            }.onSuccess { coinDto ->
                val portfolioCoinEntity = portfolioDao.getCoinById(coinId)
                return if (portfolioCoinEntity != null) {
                    Result.Success(portfolioCoinEntity.toPortfolioCoinModel(coinDto.data.coin.price ?: 0.0))
                } else {
                    Result.Success(null)
                }
            }
        return Result.Error(DataError.Remote.UNKNOWN)
    }

    override suspend fun savePortfolioCoin(portfolioCoinModel: PortfolioCoinModel): EmptyResult<DataError.Local> {
        try {
            portfolioDao.insert(portfolioCoinModel.toPortfolioCoinEntity())
            return Result.Success(Unit)
        } catch (e: SQLiteException) {
            return Result.Error(DataError.Local.DISK_FULL)
        }
    }

    override suspend fun removeCoinFromPortfolio(coinId: String) {
        portfolioDao.deletePortfolioItem(coinId)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun calculateTotalPortfolioValue(): Flow<Result<Double, DataError.Remote>> {
        return portfolioDao.getAllOwnedCoins().flatMapLatest { portfolioCoinEntities ->
            if (portfolioCoinEntities.isEmpty()) {
                flow {
                    emit(Result.Success(0.0))
                }
            } else {
                flow {
                    val apiResult = coinsRemoteDataSource.getListOfCoins()
                    apiResult.onError {
                        emit(Result.Error(it))
                    }.onSuccess { coinsDto ->
                        val totalValue = portfolioCoinEntities.sumOf { ownedCoin ->
                            val coinPrice = coinsDto.data?.coins?.find { it.uuid == ownedCoin.coinId }?.price ?: 0.0
                            ownedCoin.amountOwned * coinPrice
                        }
                        emit(Result.Success(totalValue))
                    }
                }
            }
        }.catch {
            emit(Result.Error(DataError.Remote.UNKNOWN))
        }
    }

    override fun totalBalance(): Flow<Result<Double, DataError.Remote>> {
        return combine(
            cashBalance(),
            calculateTotalPortfolioValue()
        ) { cashBalance, portfolioResult ->
            when (portfolioResult) {
                is Result.Success -> {
                    Result.Success(cashBalance + portfolioResult.data)
                }

                is Result.Error -> {
                    Result.Error(portfolioResult.error)
                }
            }
        }.catch {
            emit(Result.Error(DataError.Remote.UNKNOWN))
        }
    }

    override fun cashBalance(): Flow<Double> {
        return flow {
            emit(userBalanceDao.getCashBalance() ?: 10000.0)
        }
    }

    override suspend fun updateCashBalance(newBalance: Double) {
        userBalanceDao.updateBalance(newBalance)
    }
}
