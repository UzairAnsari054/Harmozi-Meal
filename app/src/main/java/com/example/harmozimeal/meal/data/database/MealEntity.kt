package com.example.harmozimeal.meal.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class MealEntity(
    @PrimaryKey(autoGenerate = false) val id: String,
    val name: String,
    val imageUrl: String,
    val category: String,
    val origin: String,
)
