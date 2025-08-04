package org.example.project.feature.portfolio.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface UserBalanceDao {
    @Query("SELECT cashBalance FROM user_balance_entity WHERE id = 1")
    suspend fun getCashBalance(): Double?

    @Upsert
    suspend fun insertBalance(userBalanceEntity: UserBalanceEntity)

    @Query("UPDATE user_balance_entity SET cashBalance = :newBalance WHERE id = 1")
    suspend fun updateBalance(newBalance: Double)
}