package com.example.harmozimeal.meal.data.mappers

import com.example.harmozimeal.meal.data.database.MealEntity
import com.example.harmozimeal.meal.data.dto.meal_details.MealDetailsDto
import com.example.harmozimeal.meal.data.dto.meal_search.SearchedMealDto
import com.example.harmozimeal.meal.domain.Meal

fun SearchedMealDto.toMeal(): Meal {
    return Meal(
        id = id,
        name = name,
        imageUrl = imageUrl,
        category = category,
        origin = origin,
    )
}


fun MealDetailsDto.toMeal(): Meal {
    return Meal(
        id = id,
        name = name,
        imageUrl = imageUrl,
        category = category,
        origin = origin,
    )
}

fun Meal.toMealEntity(): MealEntity {
    return MealEntity(
        id = id,
        name = name,
        imageUrl = imageUrl,
        category = category,
        origin = origin,
    )
}


fun MealEntity.toMeal(): Meal {
    return Meal(
        id = id,
        name = name,
        imageUrl = imageUrl,
        category = category,
        origin = origin,
    )
}