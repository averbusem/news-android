package com.example.newsandroid.data.model

import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

data class SearchResponse(
    val response: SearchResult
)

data class SearchResult(
    val status: String,
    val total: Int,
    val pages: Int,
    val currentPage: Int,
    val results: List<Article>
)

data class Article(
    val id: String,
    val webTitle: String,
    val webPublicationDate: String,
    val fields: Fields?
)

data class Fields(
    val thumbnail: String?,
    val trailText: String?
)

data class ItemResponse(
    val response: ItemResponseContent
)

data class ItemResponseContent(
    val content: ArticleDetail
)

data class ArticleDetail(
    val id: String,
    val webTitle: String,
    val webPublicationDate: String,
    val fields: DetailFields?
) {
    val formattedDate: String
        get() = try {
            val parsed = ZonedDateTime.parse(webPublicationDate)
            val formatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(Locale.ENGLISH)
            parsed.format(formatter)
        } catch (e: Exception) {
            webPublicationDate
        }
}

data class DetailFields(
    val thumbnail: String?,
    val body: String?,
    val byline: String?
)
