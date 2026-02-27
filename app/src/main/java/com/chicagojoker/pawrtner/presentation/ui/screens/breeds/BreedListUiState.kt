package com.chicagojoker.pawrtner.presentation.ui.screens.breeds

import com.chicagojoker.pawrtner.domain.model.DogListItem

data class BreedListUiState(
    val query: String = "",
    val items: List<DogListItem> = emptyList(),
    val isLoadingInitial: Boolean = false,
    val isLoadingMore: Boolean = false,
    val isEnd: Boolean = false,       // true when a page returns < 20
    val error: String? = null
)