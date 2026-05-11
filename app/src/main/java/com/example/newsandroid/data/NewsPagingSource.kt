package com.example.newsandroid.data

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.newsandroid.data.api.GuardianApi
import com.example.newsandroid.data.model.Article
import retrofit2.HttpException
import java.io.IOException

class NewsPagingSource(
    private val api: GuardianApi,
    private val apiKey: String
) : PagingSource<Int, Article>() {

    override fun getRefreshKey(state: PagingState<Int, Article>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Article> {
        val page = params.key ?: 1
        return try {
            val response = api.getArticles(
                page = page,
                apiKey = apiKey
            )
            val searchResult = response.response
            val articles = searchResult.results

            LoadResult.Page(
                data = articles,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (page >= searchResult.pages) null else page + 1
            )
        } catch (e: IOException) {
            LoadResult.Error(e)
        } catch (e: HttpException) {
            LoadResult.Error(e)
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}
