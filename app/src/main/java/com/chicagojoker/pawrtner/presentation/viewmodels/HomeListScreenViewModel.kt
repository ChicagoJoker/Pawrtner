package com.chicagojoker.pawrtner.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chicagojoker.pawrtner.presentation.ui.screens.breeds.BreedListUiState
import com.chicagojoker.pawrtner.domain.repository.DogsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val PAGE_SIZE = 20

@HiltViewModel
class HomeListScreenViewModel @Inject constructor(
    private val dogsRepository: DogsRepository
) : ViewModel() {

    private val _ui = MutableStateFlow(BreedListUiState())
    val ui: StateFlow<BreedListUiState> = _ui

    private var searchJob: Job? = null
    private var nextOffSet = 0

    init {
        submitQuery("schnauzer")
    }

    private fun submitQuery(query: String) {
        viewModelScope.launch {
            nextOffSet = 0
            _ui.update {
                it.copy(
                    isLoadingInitial = true,
                    items = emptyList(),
                    isEnd = false,
                    error = null
                )
            }
            try {
                val page = dogsRepository.searchList(name = query, offset = 0)
                nextOffSet = page.size
                _ui.update {
                    it.copy(
                        items = page,
                        isLoadingInitial = false,
                        isEnd = page.size < PAGE_SIZE
                    )
                }

            } catch (t: Throwable) {
                _ui.update { it.copy(isLoadingInitial = false, error = t.message ?: "Error") }
            }
        }
    }

    fun loadMore(){
        if (_ui.value.isLoadingInitial || _ui.value.isLoadingMore || _ui.value.isEnd) return

        viewModelScope.launch {
            _ui.update { it.copy(isLoadingMore = true, error = null) }
            try {
                val page = dogsRepository.searchList(
                    name = _ui.value.query.ifBlank { "schnauzer" },
                    offset = nextOffSet
                )
                nextOffSet += page.size
                _ui.update {
                    it.copy(
                        items = it.items + page,
                        isLoadingMore = false,
                        isEnd = page.size < PAGE_SIZE
                    )
                }
            } catch (t: Throwable) {
                _ui.update { it.copy(isLoadingMore = false, error = t.message ?: "Error") }
            }
        }
    }

    fun retry() {
        submitQuery(_ui.value.query.ifBlank { "a" })
    }

    //On query changes
    fun onQueryChanges(newQuery: String) {
        _ui.update { it.copy(query = newQuery, error = null) }
        //debounce typing
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(350)
            submitQuery(newQuery.ifBlank { "schnauzer" })
        }
    }


}