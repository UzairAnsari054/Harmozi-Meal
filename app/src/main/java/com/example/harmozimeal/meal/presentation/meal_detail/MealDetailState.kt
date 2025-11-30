package com.example.harmozimeal.meal.presentation.meal_detail

import com.example.harmozimeal.meal.domain.Meal

data class MealDetailState(
    val isLoading: Boolean = true,
    val isFavorite: Boolean = false,
    val meal: Meal? = null
)
