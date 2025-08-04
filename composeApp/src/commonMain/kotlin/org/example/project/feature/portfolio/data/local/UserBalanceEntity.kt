package org.example.project.feature.portfolio.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("user_balance_entity")
data class UserBalanceEntity(
    @PrimaryKey val id: Int = 1,
    val cashBalance: Double,
)