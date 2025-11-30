@file:OptIn(ExperimentalLayoutApi::class)

package com.example.harmozimeal.meal.presentation.meal_detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.harmozimeal.R
import com.example.harmozimeal.core.presentation.theme.SandYellow
import com.example.harmozimeal.meal.presentation.meal_detail.components.BlurredImageBackground
import com.example.harmozimeal.meal.presentation.meal_detail.components.MealChip
import com.example.harmozimeal.meal.presentation.meal_detail.components.ChipSize
import com.example.harmozimeal.meal.presentation.meal_detail.components.TitledContent
import kotlin.math.round

@Composable
fun MealDetailScreenRoot(
    viewModel: MealDetailViewModel,
    onBackClick: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    MealDetailScreen(
        state = state,
        onAction = { action ->
            when (action) {
                is MealDetailAction.OnBackClick -> onBackClick()
                else -> Unit
            }
            viewModel.onAction(action)
        }
    )
}

@Composable
private fun MealDetailScreen(
    state: MealDetailState,
    onAction: (MealDetailAction) -> Unit
) {
    BlurredImageBackground(
        imageUrl = state.meal?.imageUrl,
        isFavorite = state.isFavorite,
        onFavoriteClick = {
            onAction(MealDetailAction.OnFavoriteClick)
        },
        onBackClick = {
            onAction(MealDetailAction.OnBackClick)
        },
        modifier = Modifier.fillMaxSize()
    ) {
        if (state.meal != null) {
            Column(
                modifier = Modifier
                    .widthIn(max = 700.dp)
                    .fillMaxWidth()
                    .padding(
                        vertical = 16.dp,
                        horizontal = 24.dp
                    )
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = state.meal.name,
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = state.meal.category,
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center
                )
                Row(
                    modifier = Modifier
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    TitledContent(
                        title = stringResource(R.string.rating),
                    ) {
                        MealChip {
                            Text(
                                text = "${round(5.434 * 10) / 10.0}"
                            )
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = SandYellow
                            )
                        }
                    }
                    TitledContent(
                        title = stringResource(R.string.pages),
                    ) {
                        MealChip {
                            Text(text = 356.toString())
                        }
                    }
                }
                Text(
                    text = stringResource(R.string.synopsis),
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier
                        .align(Alignment.Start)
                        .fillMaxWidth()
                        .padding(
                            top = 24.dp,
                            bottom = 8.dp
                        )
                )
                if (state.isLoading) {
                    CircularProgressIndicator()
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                    }
                } else {
                    Text(
                        text = state.meal.origin,
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Justify,
                        color = Color.Black,
                        modifier = Modifier
                            .padding(vertical = 8.dp)
                    )
                }
            }
        }
    }
}