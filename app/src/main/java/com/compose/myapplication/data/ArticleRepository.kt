package com.compose.myapplication.data

import androidx.compose.runtime.mutableStateListOf
import com.compose.myapplication.model.Article

/**
 * Single source of truth for article data and bookmark state.
 *
 * Bookmark state is maintained in-memory using a [mutableStateListOf] (SnapshotStateList).
 * Because it integrates with Compose's snapshot system, reading [bookmarkedIds] inside
 * a Composable or ViewModel collecting state will trigger recomposition automatically.
 *
 * Usage: obtain the singleton via [ArticleRepository.getInstance].
 */
class ArticleRepository private constructor() {

    // ─── Reactive Bookmark State ───────────────────────────────────────────────
    // Public SnapshotStateList — Compose can observe .size and .contains() reactively
    val bookmarkedIds = mutableStateListOf<Int>()

    // ─── Article Access ────────────────────────────────────────────────────────

    /**
     * Returns all articles with [Article.isBookmarked] populated from current state.
     */
    fun getAllArticles(): List<Article> =
        FakeArticleDataSource.articles.map { it.copy(isBookmarked = bookmarkedIds.contains(it.id)) }

    /**
     * Returns a single article by [id], or null if not found.
     */
    fun getArticleById(id: Int): Article? =
        FakeArticleDataSource.articles
            .find { it.id == id }
            ?.copy(isBookmarked = bookmarkedIds.contains(id))

    /**
     * Returns articles filtered by [category]. Returns all if "Latest" or blank.
     */
    fun getArticlesByCategory(category: String): List<Article> {
        val all = getAllArticles()
        return if (category.isBlank() || category.equals("Latest", ignoreCase = true)) {
            all
        } else {
            all.filter { it.category.equals(category, ignoreCase = true) }
        }
    }

    /**
     * Returns articles whose [Article.title] contains [query] (case-insensitive).
     * Returns all articles if [query] is blank.
     */
    fun searchArticles(query: String): List<Article> {
        val all = getAllArticles()
        return if (query.isBlank()) all
        else all.filter { it.title.contains(query, ignoreCase = true) }
    }

    /** Returns all currently bookmarked articles. */
    fun getBookmarkedArticles(): List<Article> = getAllArticles().filter { it.isBookmarked }

    /**
     * Toggles bookmark state for the article with [articleId].
     * Adds if not saved; removes if already saved.
     */
    fun toggleBookmark(articleId: Int) {
        if (bookmarkedIds.contains(articleId)) bookmarkedIds.remove(articleId)
        else bookmarkedIds.add(articleId)
    }

    /** Removes the article with [articleId] from bookmarks. No-op if not bookmarked. */
    fun removeBookmark(articleId: Int) {
        bookmarkedIds.remove(articleId)
    }

    /** Returns true if the article with [articleId] is currently bookmarked. */
    fun isBookmarked(articleId: Int): Boolean = bookmarkedIds.contains(articleId)

    /** Reactive bookmark count — safe to read inside @Composable functions. */
    val bookmarkCount: Int get() = bookmarkedIds.size

    // ─── Singleton ─────────────────────────────────────────────────────────────

    companion object {
        @Volatile
        private var instance: ArticleRepository? = null

        fun getInstance(): ArticleRepository =
            instance ?: synchronized(this) {
                instance ?: ArticleRepository().also { instance = it }
            }
    }
}
