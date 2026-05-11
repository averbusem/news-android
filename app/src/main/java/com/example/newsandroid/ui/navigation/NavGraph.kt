package com.example.newsandroid.ui.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.newsandroid.ui.detail.NewsDetailScreen
import com.example.newsandroid.ui.list.NewsListScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "news_list") {
        composable("news_list") {
            NewsListScreen(
                onArticleClick = { articleId ->
                    val encodedId = Uri.encode(articleId)
                    navController.navigate("news_detail/$encodedId")
                }
            )
        }
        
        composable(
            route = "news_detail/{articleId}",
            arguments = listOf(navArgument("articleId") { type = NavType.StringType })
        ) {
            NewsDetailScreen(
                onNavigateUp = { navController.popBackStack() }
            )
        }
    }
}
