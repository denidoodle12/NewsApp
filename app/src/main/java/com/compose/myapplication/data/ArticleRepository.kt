package com.compose.myapplication.data

import androidx.compose.runtime.mutableStateListOf
import com.compose.myapplication.model.Article

/**
 * Single source of truth for article data and bookmark state.
 *
 * Bookmark state is maintained in-memory using a [mutableStateListOf] (fake list),
 * satisfying the optional criteria without requiring a database.
 *
 * Usage: Use [ArticleRepository.getInstance] to obtain the singleton instance.
 * The companion object ensures a single shared state across all ViewModels.
 */
class ArticleRepository private constructor() {

    // ─── Private State ─────────────────────────────────────────────────────────

    // Set of bookmarked article IDs — drives bookmark state across all screens
    private val _bookmarkedIds = mutableStateListOf<Int>()

    // ─── Public API ────────────────────────────────────────────────────────────

    /**
     * Returns the full list of articles, with [Article.isBookmarked] populated
     * based on the current bookmark state.
     */
    fun getAllArticles(): List<Article> {
        return FakeArticleDataSource.articles.map { article ->
            article.copy(isBookmarked = _bookmarkedIds.contains(article.id))
        }
    }

    /**
     * Returns a single article by [id], or null if not found.
     * Bookmark state is applied.
     */
    fun getArticleById(id: Int): Article? {
        return FakeArticleDataSource.articles
            .find { it.id == id }
            ?.copy(isBookmarked = _bookmarkedIds.contains(id))
    }

    /**
     * Returns all articles whose [Article.category] matches [category] (case-insensitive).
     * Returns all articles if [category] is "Latest" or blank.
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
        return if (query.isBlank()) {
            all
        } else {
            all.filter { it.title.contains(query, ignoreCase = true) }
        }
    }

    /**
     * Returns all articles that have been bookmarked by the user.
     */
    fun getBookmarkedArticles(): List<Article> {
        return getAllArticles().filter { it.isBookmarked }
    }

    /**
     * Toggles the bookmark state of the article with [articleId].
     * Adds to bookmarks if not already saved; removes if already saved.
     */
    fun toggleBookmark(articleId: Int) {
        if (_bookmarkedIds.contains(articleId)) {
            _bookmarkedIds.remove(articleId)
        } else {
            _bookmarkedIds.add(articleId)
        }
    }

    /**
     * Removes the article with [articleId] from bookmarks.
     * No-op if the article is not bookmarked.
     */
    fun removeBookmark(articleId: Int) {
        _bookmarkedIds.remove(articleId)
    }

    /**
     * Returns true if the article with [articleId] is currently bookmarked.
     */
    fun isBookmarked(articleId: Int): Boolean {
        return _bookmarkedIds.contains(articleId)
    }

    /**
     * Returns the current count of bookmarked articles.
     */
    fun getBookmarkCount(): Int = _bookmarkedIds.size

    // ─── Singleton ─────────────────────────────────────────────────────────────

    companion object {
        @Volatile
        private var instance: ArticleRepository? = null

        fun getInstance(): ArticleRepository {
            return instance ?: synchronized(this) {
                instance ?: ArticleRepository().also { instance = it }
            }
        }
    }
}
