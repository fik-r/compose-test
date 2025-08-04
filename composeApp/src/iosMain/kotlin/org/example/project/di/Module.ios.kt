package org.example.project.di

import androidx.room.RoomDatabase
import io.ktor.client.engine.*
import io.ktor.client.engine.darwin.*
import org.example.project.core.database.PortfolioDatabase
import org.example.project.core.database.getPortfolioDatabaseBuilder
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

actual val platformModule = module {
    single<HttpClientEngine> { Darwin.create() }
    singleOf(::getPortfolioDatabaseBuilder).bind<RoomDatabase.Builder<PortfolioDatabase>>()
}