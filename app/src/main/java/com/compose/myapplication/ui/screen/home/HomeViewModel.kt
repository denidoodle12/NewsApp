package com.compose.myapplication.ui.screen.home

import androidx.lifecycle.ViewModel
import com.compose.myapplication.data.ArticleRepository
import com.compose.myapplication.model.Article
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel for [HomeScreen].
 *
 * Manages selected category and article list state. Bookmark toggle
 * goes through [ArticleRepository] and triggers a list refresh so
 * [Article.isBookmarked] stays in sync with the UI.
 */
class HomeViewModel : ViewModel() {

    private val repository = ArticleRepository.getInstance()

    // ─── Available Categories ──────────────────────────────────────────────────
    val categories = listOf("Latest", "For You", "World", "Local", "Politics", "Tech", "Culture", "Science")

    // ─── UI State ──────────────────────────────────────────────────────────────
    private val _selectedCategory = MutableStateFlow("Latest")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _articles = MutableStateFlow<List<Article>>(emptyList())
    val articles: StateFlow<List<Article>> = _articles.asStateFlow()

    init {
        loadArticles()
    }

    // ─── Actions ───────────────────────────────────────────────────────────────

    /** Switches to [category] and refreshes the article list. */
    fun selectCategory(category: String) {
        _selectedCategory.update { category }
        loadArticles()
    }

    /**
     * Toggles bookmark state for [articleId] and refreshes the list
     * so the bookmark icon in [HomeScreen] reflects the new state.
     */
    fun toggleBookmark(articleId: Int) {
        repository.toggleBookmark(articleId)
        loadArticles()
    }

    // ─── Private ───────────────────────────────────────────────────────────────

    private fun loadArticles() {
        _articles.update { repository.getArticlesByCategory(_selectedCategory.value) }
    }
}
