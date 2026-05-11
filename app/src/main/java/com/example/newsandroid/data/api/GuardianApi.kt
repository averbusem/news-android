package com.example.newsandroid.data.api

import com.example.newsandroid.data.model.SearchResponse
import com.example.newsandroid.data.model.ItemResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GuardianApi {
    @GET("search")
    suspend fun getArticles(
        @Query("section") section: String = "technology",
        @Query("type") type: String = "article",
        @Query("show-fields") showFields: String = "thumbnail,trailText",
        @Query("page-size") pageSize: Int = 20,
        @Query("page") page: Int,
        @Query("api-key") apiKey: String
    ): SearchResponse

    @GET("{article-id}")
    suspend fun getArticle(
        @Path("article-id", encoded = true) articleId: String,
        @Query("show-fields") showFields: String = "thumbnail,body,byline",
        @Query("api-key") apiKey: String
    ): ItemResponse
}
