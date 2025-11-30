package com.example.harmozimeal.meal.domain

import com.example.harmozimeal.core.domain.DataError
import com.example.harmozimeal.core.domain.EmptyResult
import com.example.harmozimeal.core.domain.Result
import kotlinx.coroutines.flow.Flow

interface MealRepository {
    suspend fun searchMeals(query: String): Result<List<Meal>, DataError.Remote>
    suspend fun getMealDetails(mealId: String): Result<Meal, DataError>

    fun getFavoriteMeals(): Flow<List<Meal>>
    fun isMealFavorite(id: String): Flow<Boolean>
    suspend fun markAsFavorite(meal: Meal): EmptyResult<DataError.Local>
    suspend fun deleteFromFavorites(id: String)
}