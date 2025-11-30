package com.example.harmozimeal.meal.presentation.meal_detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.harmozimeal.app.Route
import com.example.harmozimeal.core.domain.onSuccess
import com.example.harmozimeal.meal.domain.MealRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MealDetailViewModel(
    private val mealRepository: MealRepository,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val mealId = savedStateHandle.toRoute<Route.MealDetail>().id

    private val _state = MutableStateFlow(MealDetailState())
    val state = _state
        .onStart {
            fetchMealDetails()
            observeFavoriteStatus()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )

    fun onAction(action: MealDetailAction) {
        when (action) {
            is MealDetailAction.OnFavoriteClick -> {
                viewModelScope.launch {
                    if (state.value.isFavorite) {
                        mealRepository.deleteFromFavorites(mealId)
                    } else {
                        state.value.meal?.let { meal ->
                            mealRepository.markAsFavorite(meal)
                        }
                    }
                }
            }

            else -> Unit
        }
    }

    private fun observeFavoriteStatus() {
        mealRepository
            .isMealFavorite(mealId)
            .onEach { isFavorite ->
                _state.update { it.copy(
                    isFavorite = isFavorite
                ) }
            }
            .launchIn(viewModelScope)
    }

    private fun fetchMealDetails() {
        viewModelScope.launch {
            mealRepository
                .getMealDetails(mealId)
                .onSuccess { mealDetails ->
                    _state.update {
                        it.copy(
                            meal = mealDetails,
                            isLoading = false
                        )
                    }
                }
        }
    }
}