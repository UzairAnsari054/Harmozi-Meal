package com.example.harmozimeal.meal.data.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [MealEntity::class],
    version = 1
)
abstract class FavoriteMealDatabase: RoomDatabase() {
    abstract fun favoriteMealDao(): FavoriteMealDao

    companion object {
        const val DB_NAME = "meal.db"
    }
}