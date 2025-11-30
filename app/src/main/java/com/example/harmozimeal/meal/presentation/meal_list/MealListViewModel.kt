package com.example.harmozimeal.meal.presentation.meal_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.harmozimeal.core.domain.onError
import com.example.harmozimeal.core.domain.onSuccess
import com.example.harmozimeal.core.presentation.toUiText
import com.example.harmozimeal.meal.domain.Meal
import com.example.harmozimeal.meal.domain.MealRepository
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MealListViewModel(
    private val mealRepository: MealRepository
) : ViewModel() {

    private val cachedMeals: List<Meal> = emptyList()
    private var searchJob: Job? = null
    private var observeFavoriteJob: Job? = null


    private val _state = MutableStateFlow(MealListState())
    val state = _state
        .onStart {
            if (cachedMeals.isEmpty()) {
                observeSearchQuery()
            }
            observeFavoriteMeals()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )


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

    private fun observeFavoriteMeals() {
        observeFavoriteJob?.cancel()
        observeFavoriteJob = mealRepository
            .getFavoriteMeals()
            .onEach { favoriteMeals ->
                _state.update { it.copy(
                    favoriteMeals = favoriteMeals
                ) }
            }
            .launchIn(viewModelScope)
    }


    @OptIn(FlowPreview::class)
    private fun observeSearchQuery() {
        state
            .map { it.searchQuery }
            .distinctUntilChanged()
            .debounce(500L)
            .onEach { query ->
                when {
                    query.isBlank() -> {
                        _state.update {
                            it.copy(
                                errorMessage = null,
                                searchResults = cachedMeals
                            )
                        }
                    }

                    query.length >= 2 -> {
                        searchJob?.cancel()
                        searchJob = searchMeals(query)
                    }
                }
            }
            .launchIn(viewModelScope)
    }

    private fun searchMeals(query: String) = viewModelScope.launch {
        _state.update {
            it.copy(
                isLoading = true
            )
        }

        mealRepository
            .searchMeals(query)
            .onSuccess { searchResults ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = null,
                        searchResults = searchResults
                    )
                }
            }
            .onError { error ->
                _state.update {
                    it.copy(
                        searchResults = emptyList(),
                        isLoading = false,
                        errorMessage = error.toUiText()
                    )
                }
            }
    }
}
 