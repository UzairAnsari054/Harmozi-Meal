package com.example.harmozimeal.meal.data.dto.meal_search

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SearchResponseDto(
    @SerialName("meals") val results: List<SearchedMealDto>,
)
