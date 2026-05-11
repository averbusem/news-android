package com.example.newsandroid.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsandroid.data.NewsRepository
import com.example.newsandroid.data.model.ArticleDetail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class DetailUiState {
    object Loading : DetailUiState()
    data class Success(val article: ArticleDetail) : DetailUiState()
    data class Error(val message: String) : DetailUiState()
}

class NewsDetailViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val repository = NewsRepository
    
    private val articleId: String = checkNotNull(savedStateHandle["articleId"]) {
        "articleId is missing in SavedStateHandle"
    }

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        loadArticle()
    }

    fun loadArticle() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            try {
                val article = repository.getArticleDetail(articleId)
                _uiState.value = DetailUiState.Success(article)
            } catch (e: Exception) {
                _uiState.value = DetailUiState.Error(e.localizedMessage ?: "Unknown error")
            }
        }
    }
}
