package com.example.harmozimeal.meal.data.network

import com.example.harmozimeal.core.data.safeCall
import com.example.harmozimeal.core.domain.DataError
import com.example.harmozimeal.core.domain.Result
import com.example.harmozimeal.meal.data.dto.meal_details.MealDetailsResponseDto
import com.example.harmozimeal.meal.data.dto.meal_search.SearchResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

private const val BASE_URL = "https://themealdb.com/api/json/v1/1"

class KtorRemoteMealDataSource(
    private val httpClient: HttpClient
) : RemoteMealDataSource {
    override suspend fun searchMeals(
        query: String
    ): Result<SearchResponseDto, DataError.Remote> {
        return safeCall {
            httpClient.get(
                urlString = "$BASE_URL/search.php"
            ) {
                parameter("s", query)
            }
        }
    }

    override suspend fun getMealDetails(
        mealId: String
    ): Result<MealDetailsResponseDto, DataError.Remote> {
        return safeCall {
            httpClient.get(
                urlString = "$BASE_URL/lookup.php"
            ) {
                parameter("i", mealId)
            }
        }
    }
}