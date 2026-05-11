package com.example.newsandroid.data

import android.util.LruCache
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.newsandroid.data.api.RetrofitInstance
import com.example.newsandroid.data.model.Article
import com.example.newsandroid.data.model.ArticleDetail
import kotlinx.coroutines.flow.Flow

object NewsRepository {
    private val api = RetrofitInstance.api
    private const val API_KEY = "acdb1be9-f644-48b0-ae36-6a37fa9c9053"

    private val detailCache = LruCache<String, ArticleDetail>(50)

    fun getArticlesPager(): Flow<PagingData<Article>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { NewsPagingSource(api, API_KEY) }
        ).flow
    }

    suspend fun getArticleDetail(id: String): ArticleDetail {
        detailCache.get(id)?.let { return it }

        val response = api.getArticle(
            articleId = id,
            apiKey = API_KEY
        )
        val articleDetail = response.response.content
        detailCache.put(id, articleDetail)
        
        return articleDetail
    }
}
