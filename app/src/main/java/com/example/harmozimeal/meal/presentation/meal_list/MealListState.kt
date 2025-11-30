package com.example.harmozimeal.meal.presentation.meal_list

import com.example.harmozimeal.core.presentation.UiText
import com.example.harmozimeal.meal.domain.Meal

data class MealListState(
    val searchQuery: String = "Beef",
//    val searchResults: List<Meal> = meals,
    val searchResults: List<Meal> = emptyList(),
    val favoriteMeals: List<Meal> = emptyList(),
    val selectedTabIndex: Int = 0,
    val isLoading: Boolean = true,
    val errorMessage: UiText? = null
)

//private val meals = (1..100).map {
//    Meal(
//        id = it.toString(),
//        name = "Meal $it",
//        imageUrl = "https://test.com",
//        category = "Vegetarian",
//        origin = "Italy",
//    )
//}
