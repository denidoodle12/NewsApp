package com.compose.myapplication

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.compose.myapplication.data.ArticleRepository
import com.compose.myapplication.navigation.Screen
import com.compose.myapplication.ui.components.BottomBar
import com.compose.myapplication.ui.screen.about.AboutScreen
import com.compose.myapplication.ui.screen.detail.DetailScreen
import com.compose.myapplication.ui.screen.home.HomeScreen
import com.compose.myapplication.ui.screen.library.LibraryScreen
import com.compose.myapplication.ui.screen.search.SearchScreen

/**
 * Root composable for The Chronicle app.
 *
 * Owns the [NavController], [Scaffold], and [BottomBar]. The bottom bar is
 * hidden when the user navigates to the Detail screen.
 *
 * [innerPadding] is forwarded to each main screen as [contentPadding] so that
 * every scrollable list naturally accounts for both the status-bar top inset
 * and the bottom-navigation-bar bottom inset — without any wrapper Surface.
 */
@Composable
fun NewsApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val repository = remember { ArticleRepository.getInstance() }

    // Observe current back stack for route-aware UI decisions
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Screen.Home.route

    // Hide bottom bar on detail screen
    val showBottomBar = !currentRoute.startsWith("detail/")

    // Reads bookmarkedIds.size from SnapshotStateList — reactive inside composable
    val bookmarkCount = repository.bookmarkedIds.size

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color.White,
        bottomBar = {
            if (showBottomBar) {
                BottomBar(
                    currentRoute = currentRoute,
                    bookmarkCount = bookmarkCount,
                    onNavigate = { screen ->
                        navController.navigate(screen.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        // NavHost occupies the full screen. innerPadding is forwarded as contentPadding
        // to each screen's scrollable list so items are never hidden behind the
        // status bar (top) or the bottom navigation bar (bottom).
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.fillMaxSize(),
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            // ── Home ──────────────────────────────────────────────────────────
            composable(route = Screen.Home.route) {
                HomeScreen(
                    onArticleClick = { articleId ->
                        navController.navigate(Screen.Detail.createRoute(articleId))
                    },
                    contentPadding = innerPadding
                )
            }

            // ── Search ────────────────────────────────────────────────────────
            composable(route = Screen.Search.route) {
                SearchScreen(
                    onArticleClick = { articleId ->
                        navController.navigate(Screen.Detail.createRoute(articleId))
                    },
                    contentPadding = innerPadding
                )
            }

            // ── Library ───────────────────────────────────────────────────────
            composable(route = Screen.Library.route) {
                LibraryScreen(
                    onArticleClick = { articleId ->
                        navController.navigate(Screen.Detail.createRoute(articleId))
                    },
                    contentPadding = innerPadding
                )
            }

            // ── About ─────────────────────────────────────────────────────────
            composable(route = Screen.About.route) {
                AboutScreen(contentPadding = innerPadding)
            }

            // ── Detail ────────────────────────────────────────────────────────
            composable(
                route = Screen.Detail.route,
                arguments = listOf(
                    navArgument(Screen.Detail.ARG_ARTICLE_ID) {
                        type = NavType.IntType
                    }
                )
            ) { backStackEntry ->
                val articleId = backStackEntry.arguments
                    ?.getInt(Screen.Detail.ARG_ARTICLE_ID) ?: 0

                // DetailScreen manages its own insets (hero image is full-bleed,
                // overlay icons apply statusBarsPadding internally).
                DetailScreen(
                    articleId = articleId,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}
