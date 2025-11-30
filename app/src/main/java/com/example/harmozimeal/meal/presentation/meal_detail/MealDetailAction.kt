package com.example.harmozimeal.meal.presentation.meal_detail

sealed interface MealDetailAction {
    data object OnBackClick: MealDetailAction
    data object OnFavoriteClick: MealDetailAction
}