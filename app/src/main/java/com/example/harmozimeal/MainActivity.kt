package com.example.harmozimeal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import com.example.harmozimeal.core.presentation.theme.HarmoziMealTheme
import com.example.harmozimeal.meal.presentation.meal_list.MealListScreenRoot
import com.example.harmozimeal.meal.presentation.meal_list.MealListViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HarmoziMealTheme {
                MealListScreenRoot(
                    viewModel = remember { MealListViewModel() },
                    onMealClick = {}
                )
            }
        }
    }
}