package com.example.harmozimeal.meal.presentation.meal_list

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MealListViewModel : ViewModel() {

    private val _state = MutableStateFlow(MealListState())
    val state = _state.asStateFlow()

    fun onAction(action: MealListAction) {
        when (action) {
            is MealListAction.OnMealClick -> {}
            is MealListAction.OnSearchQueryChange -> {
                _state.update {
                    it.copy(searchQuery = action.query)
                }
            }

            is MealListAction.OnTabSelected -> {
                _state.update {
                    it.copy(selectedTabIndex = action.index)
                }
            }
        }
    }
}