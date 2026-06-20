package com.compose.myapplication

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
 * hidden (animated slide-out) when the user navigates to the Detail screen.
 *
 * Bookmark count is read from [ArticleRepository] and passed down to
 * [BottomBar] as a plain [Int] to avoid unnecessary recomposition.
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

    // Bookmark count drives the Library tab badge
    // Re-reads on every recomposition triggered by SnapshotStateList changes
    var bookmarkCount by remember { mutableIntStateOf(0) }
    bookmarkCount = repository.getBookmarkCount()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color.White,
        bottomBar = {
            BottomBar(
                currentRoute = currentRoute,
                bookmarkCount = bookmarkCount,
                onNavigate = { screen ->
                    navController.navigate(screen.route) {
                        // Pop up to start destination to avoid building a large back stack
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                visible = showBottomBar
            )
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = Color.White
        ) {
            NavHost(
                navController = navController,
                startDestination = Screen.Home.route,
                enterTransition = { EnterTransition.None },
                exitTransition = { ExitTransition.None }
            ) {
                // ── Home ──────────────────────────────────────────────────────
                composable(route = Screen.Home.route) {
                    HomeScreen(
                        onArticleClick = { articleId ->
                            navController.navigate(Screen.Detail.createRoute(articleId))
                        }
                    )
                }

                // ── Search ────────────────────────────────────────────────────
                composable(route = Screen.Search.route) {
                    SearchScreen(
                        onArticleClick = { articleId ->
                            navController.navigate(Screen.Detail.createRoute(articleId))
                        }
                    )
                }

                // ── Library ───────────────────────────────────────────────────
                composable(route = Screen.Library.route) {
                    LibraryScreen(
                        onArticleClick = { articleId ->
                            navController.navigate(Screen.Detail.createRoute(articleId))
                        }
                    )
                }

                // ── About ─────────────────────────────────────────────────────
                composable(route = Screen.About.route) {
                    AboutScreen()
                }

                // ── Detail ────────────────────────────────────────────────────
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

                    DetailScreen(
                        articleId = articleId,
                        onBackClick = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
