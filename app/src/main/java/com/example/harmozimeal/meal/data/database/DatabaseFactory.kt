//package com.example.harmozimeal.meal.data.database
//
//import android.content.Context
//import androidx.room.Room
//
//class DatabaseFactory(private val context: Context) {
//
//    fun create(): FavoriteMealDatabase {
//        return Room.databaseBuilder(
//            context,
//            FavoriteMealDatabase::class.java,
//            FavoriteMealDatabase.DB_NAME
//        ).build()
//    }
//}