package com.example.harmozimeal.meal.data.dto.meal_search

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SearchedMealDto(
    @SerialName("idMeal") val id: String,
    @SerialName("strMeal") val name: String,
    @SerialName("strMealThumb") val imageUrl: String,
    @SerialName("strCategory") val category: String,
    @SerialName("strArea") val origin: String,
)
