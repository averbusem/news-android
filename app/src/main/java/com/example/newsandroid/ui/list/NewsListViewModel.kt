package com.example.newsandroid.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.newsandroid.data.NewsRepository
import com.example.newsandroid.data.model.Article
import kotlinx.coroutines.flow.Flow

class NewsListViewModel : ViewModel() {
    private val repository = NewsRepository

    val articles: Flow<PagingData<Article>> = repository.getArticlesPager()
        .cachedIn(viewModelScope)
}
