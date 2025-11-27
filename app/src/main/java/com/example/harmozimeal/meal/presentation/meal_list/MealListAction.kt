package com.example.harmozimeal.meal.presentation.meal_list

import com.example.harmozimeal.meal.domain.Meal

sealed interface MealListAction {
    class OnSearchQueryChange(val query: String) : MealListAction
    class OnTabSelected(val index: Int) : MealListAction
    class OnMealClick(val meal: Meal) : MealListAction
}