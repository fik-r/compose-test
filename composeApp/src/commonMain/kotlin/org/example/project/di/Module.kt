package org.example.project.di

import androidx.room.RoomDatabase
import io.ktor.client.*
import org.example.project.core.database.PortfolioDatabase
import org.example.project.core.database.getPortfolioDatabase
import org.example.project.core.network.HttpClientFactory
import org.example.project.feature.coins.data.remote.impl.KtorCoinsRemoteDataSource
import org.example.project.feature.coins.domain.CoinsRemoteDataSource
import org.example.project.feature.coins.domain.usecase.GetCoinDetailsUseCase
import org.example.project.feature.coins.domain.usecase.GetCoinPriceHistoryUseCase
import org.example.project.feature.coins.domain.usecase.GetCoinsListUseCase
import org.example.project.feature.coins.presentation.CoinsListViewModel
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.bind
import org.koin.dsl.module

fun initKoin(config: KoinAppDeclaration? = null) =
    startKoin {
        config?.invoke(this)
        modules(
            networkModule,
            platformModule,
            viewModelModule,
            useCaseModule,
            dataSourceModule,
            databaseModule
        )
    }

expect val platformModule: Module

val networkModule = module {
    single<HttpClient> { HttpClientFactory.create(get()) }
}

val databaseModule = module {
    single { getPortfolioDatabase(get<RoomDatabase.Builder<PortfolioDatabase>>()) }
}

val viewModelModule = module {
    viewModel { CoinsListViewModel(get(), get()) }
}

val useCaseModule = module {
    singleOf(::GetCoinsListUseCase)
    singleOf(::GetCoinDetailsUseCase)
    singleOf(::GetCoinPriceHistoryUseCase)
}

val dataSourceModule = module {
    singleOf(::KtorCoinsRemoteDataSource).bind<CoinsRemoteDataSource>()
}