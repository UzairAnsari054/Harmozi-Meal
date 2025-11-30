package com.example.harmozimeal.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.harmozimeal.core.presentation.theme.HarmoziMealTheme
import com.example.harmozimeal.meal.presentation.meal_detail.MealDetailScreenRoot
import com.example.harmozimeal.meal.presentation.meal_detail.MealDetailViewModel
import com.example.harmozimeal.meal.presentation.meal_list.MealListScreenRoot
import com.example.harmozimeal.meal.presentation.meal_list.MealListViewModel
import com.example.harmozimeal.meal.presentation.meal_list.components.meal
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HarmoziMealTheme {
                App()
            }
        }
    }
}

@Composable
fun App() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Route.MealGraph
    ) {
        navigation<Route.MealGraph>(
            startDestination = Route.MealList
        ) {
            composable<Route.MealList>(
                exitTransition = { slideOutHorizontally() },
                popEnterTransition = { slideInHorizontally() }
            ) {
                val viewModel = koinViewModel<MealListViewModel>()

                MealListScreenRoot(
                    viewModel = viewModel,
                    onMealClick = { meal ->
                        navController.navigate(
                            Route.MealDetail(meal.id)
                        )
                    }
                )
            }

            composable<Route.MealDetail>(
                enterTransition = { slideInHorizontally { initialOffset ->
                    initialOffset
                } },
                exitTransition = { slideOutHorizontally { initialOffset ->
                    initialOffset
                } }
            ) { entry ->
                val viewModel = koinViewModel<MealDetailViewModel>()

                MealDetailScreenRoot(
                    viewModel = viewModel,
                    onBackClick = { navController.navigateUp() }
                )
            }
        }
    }
}