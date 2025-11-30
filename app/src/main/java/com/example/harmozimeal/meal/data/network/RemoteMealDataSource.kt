package com.example.harmozimeal.meal.data.network

import com.example.harmozimeal.core.domain.DataError
import com.example.harmozimeal.meal.data.dto.meal_search.SearchResponseDto
import com.example.harmozimeal.core.domain.Result
import com.example.harmozimeal.meal.data.dto.meal_details.MealDetailsResponseDto

interface RemoteMealDataSource {
    suspend fun searchMeals(
        query: String,
    ): Result<SearchResponseDto, DataError.Remote>

    suspend fun getMealDetails(
        mealId: String
    ): Result<MealDetailsResponseDto, DataError.Remote>
}