package com.example.harmozimeal.di

import androidx.room.Room
import com.example.harmozimeal.meal.data.network.KtorRemoteMealDataSource
import com.example.harmozimeal.meal.data.network.RemoteMealDataSource
import com.example.harmozimeal.meal.data.repository.DefaultMealRepository
import com.example.harmozimeal.meal.domain.MealRepository
import com.example.harmozimeal.meal.presentation.meal_list.MealListViewModel
import com.example.harmozimeal.core.data.HttpClientFactory
import com.example.harmozimeal.meal.data.database.FavoriteMealDatabase
import com.example.harmozimeal.meal.presentation.meal_detail.MealDetailViewModel
import io.ktor.client.engine.HttpClientEngine
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.dsl.bind
import org.koin.dsl.module

val sharedModule = module {
    single<HttpClientEngine> { OkHttp.create() }
    single { HttpClientFactory.create(get()) }
    singleOf(::KtorRemoteMealDataSource).bind<RemoteMealDataSource>()
    singleOf(::DefaultMealRepository).bind<MealRepository>()

    viewModelOf(::MealListViewModel)
    viewModelOf(::MealDetailViewModel)

}

val databaseModule = module {
    single {
        Room.databaseBuilder(
            get(), // Android context from Koin
            FavoriteMealDatabase::class.java,
            FavoriteMealDatabase.DB_NAME
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    single { get<FavoriteMealDatabase>().favoriteMealDao() }
}
