package com.example.harmozimeal.meal.data.repository

import android.database.sqlite.SQLiteException
import com.example.harmozimeal.core.domain.DataError
import com.example.harmozimeal.core.domain.EmptyResult
import com.example.harmozimeal.meal.data.network.RemoteMealDataSource
import com.example.harmozimeal.meal.domain.Meal
import com.example.harmozimeal.meal.domain.MealRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import com.example.harmozimeal.core.domain.Result
import com.example.harmozimeal.core.domain.map
import com.example.harmozimeal.meal.data.database.FavoriteMealDao
import com.example.harmozimeal.meal.data.mappers.toMeal
import com.example.harmozimeal.meal.data.mappers.toMealEntity
import kotlin.collections.map

class DefaultMealRepository(
    private val remoteMealDataSource: RemoteMealDataSource,
    private val favoriteMealDao: FavoriteMealDao
) : MealRepository {
    override suspend fun searchMeals(query: String): Result<List<Meal>, DataError.Remote> {
        return remoteMealDataSource
            .searchMeals(query)
            .map { dto ->
                dto.results.map { it.toMeal() }
            }
    }


    override suspend fun getMealDetails(mealId: String): Result<Meal, DataError> {
        val localResult = favoriteMealDao.getFavoriteMeal(mealId)

        return if (localResult == null) {
            remoteMealDataSource
                .getMealDetails(mealId)
                .map { dto ->
                    dto.mealDetails.map { it.toMeal() }.first()
                }
        } else {
            Result.Success(localResult.toMeal())
        }
    }


//        val localResult = favoriteMealDao.getFavoriteMeal(mealId)

//        return if (localResult == null) {
//            remoteMealDataSource
//                .getMealDetails(mealId)
//                .map { it.description }
//        } else {
//            Result.Success(localResult.description)
//        }
//    }

    override fun getFavoriteMeals(): Flow<List<Meal>> {
        return favoriteMealDao
            .getFavoriteMeals()
            .map { mealEntities ->
                mealEntities.map { it.toMeal() }
            }
    }

    override fun isMealFavorite(id: String): Flow<Boolean> {
        return favoriteMealDao
            .getFavoriteMeals()
            .map { mealEntities ->
                mealEntities.any { it.id == id }
            }
    }

    override suspend fun markAsFavorite(meal: Meal): EmptyResult<DataError.Local> {
        return try {
            favoriteMealDao.upsert(meal.toMealEntity())
            Result.Success(Unit)
        } catch (e: SQLiteException) {
            Result.Error(DataError.Local.DISK_FULL)
        }
    }

    override suspend fun deleteFromFavorites(id: String) {
        favoriteMealDao.deleteFavoriteMeal(id)
    }
}