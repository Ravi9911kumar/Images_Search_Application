package com.example.imagesearch_app.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.imagesearch_app.model.Hit
import com.example.imagesearch_app.model.ModelRepoImplementation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ImageViewModel(): ViewModel()
{
    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()


    val _qeary = MutableStateFlow("")
    fun updatequery(query :String){
        _qeary.update { query }

    }
    init{
        viewModelScope.launch {
            _qeary
                .filter { it.isNotEmpty() }
                .distinctUntilChanged()
                .debounce { 500 }
                .collectLatest { query ->
                    getImage(query)
                }
        }
    }

    private val repository : ModelRepoImplementation by lazy {
        ModelRepoImplementation()
    }

    fun getImage(query: String) {
        viewModelScope.launch {

            _uiState.update { it.copy(isLoading = true, error = "") }

            val result = repository.getResponse(query)

            if (result.isSuccess) {
                _uiState.update {
                    it.copy(
                        data = result.getOrThrow(),
                        isLoading = false
                    )
                }
            } else {
                _uiState.update {
                    it.copy(
                        error = result.exceptionOrNull()?.message ?: "Unknown Error",
                        isLoading = false
                    )
                }
            }
        }
    }



}

data class UiState(
    val isLoading: Boolean =false,
    val error :String = "",
    val data: List<Hit>? = null
)