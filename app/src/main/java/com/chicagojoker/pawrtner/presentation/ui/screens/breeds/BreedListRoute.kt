package com.chicagojoker.pawrtner.presentation.ui.screens.breeds

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.chicagojoker.pawrtner.domain.model.DogListItem
import com.chicagojoker.pawrtner.presentation.viewmodels.HomeListScreenViewModel

@Composable
fun BreedListRoute(
    onDogClick: (DogListItem) -> Unit = {}
) {
    val viewModel: HomeListScreenViewModel = hiltViewModel()
    val ui by viewModel.ui.collectAsState()

    BreedListScreen(
        state = ui,
        onQueryChange = viewModel::onQueryChanges,
        onRetry = viewModel::retry,
        onLoadMore = viewModel::loadMore,
        onDogClick = onDogClick
    )
}
