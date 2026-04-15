package com.example.geminisimilarity.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.geminisimilarity.repository.EmbeddingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class UiState(
    val isLoading: Boolean = false,
    val score: Double? = null,
    val label: String? = null,
    val error: String? = null
)

class EmbeddingViewModel : ViewModel() {

    private val repo = EmbeddingRepository()

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState

    fun compare(text1: String, text2: String) {
        viewModelScope.launch {
            _uiState.value = UiState(isLoading = true)

            runCatching {
                val vec1 = repo.embed(text1)
                val vec2 = repo.embed(text2)
                repo.cosineSimilarity(vec1, vec2)
            }.onSuccess { score ->
                _uiState.value = UiState(
                    score = score,
                    label = when {
                        score > 0.70 -> "Bahut similar"
                        score > 0.35 -> "Thoda similar"
                        else         -> "Alag alag"
                    }
                )
            }.onFailure { e ->
                _uiState.value = UiState(error = e.message ?: "Kuch galat hua")
            }
        }
    }
}
