package com.example.harmozimeal.meal.data.dto.meal_details

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MealDetailsResponseDto(
    @SerialName("meals") val mealDetails: List<MealDetailsDto>,
)
