package com.compose.myapplication.navigation

/**
 * Defines all navigation routes for The Chronicle app.
 *
 * Bottom nav destinations: [Home], [Search], [Library], [About]
 * Full-screen destination: [Detail] (hides bottom bar)
 */
sealed class Screen(val route: String) {

    /** Home feed — list of articles with category tabs */
    data object Home : Screen("home")

    /** Search screen — keyword search with popular searches + trending */
    data object Search : Screen("search")

    /** Library screen — user's saved/bookmarked articles */
    data object Library : Screen("library")

    /** About screen — developer profile and app info */
    data object About : Screen("about")

    /** Article detail screen — receives articleId as nav argument */
    data object Detail : Screen("detail/{articleId}") {
        const val ARG_ARTICLE_ID = "articleId"

        /** Creates a concrete route string for navigating to a specific article. */
        fun createRoute(articleId: Int) = "detail/$articleId"
    }
}

/** All bottom navigation bar destinations in display order. */
val bottomNavScreens = listOf(
    Screen.Home,
    Screen.Search,
    Screen.Library,
    Screen.About
)
