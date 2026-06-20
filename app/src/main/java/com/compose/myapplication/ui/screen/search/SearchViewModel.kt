package com.compose.myapplication.ui.screen.search

import androidx.lifecycle.ViewModel
import com.compose.myapplication.data.ArticleRepository
import com.compose.myapplication.model.Article
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel for [SearchScreen].
 *
 * Manages keyword search query and filtered results.
 * Empty query returns all articles (browse state).
 */
class SearchViewModel : ViewModel() {

    private val repository = ArticleRepository.getInstance()

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _results = MutableStateFlow<List<Article>>(emptyList())
    val results: StateFlow<List<Article>> = _results.asStateFlow()

    /** Trending/popular search suggestions shown before user types */
    val suggestions = listOf(
        "Quantum computing",
        "Climate change",
        "Artificial intelligence",
        "Urban rewilding",
        "Digital sovereignty",
        "Ocean energy"
    )

    init {
        // Load all articles as initial browse state
        search("")
    }

    /** Updates the search query and refreshes results. */
    fun search(query: String) {
        _query.update { query }
        _results.update { repository.searchArticles(query) }
    }

    /** Clears the current search query. */
    fun clearQuery() {
        search("")
    }

    /** Toggles bookmark for an article and refreshes results. */
    fun toggleBookmark(articleId: Int) {
        repository.toggleBookmark(articleId)
        _results.update { repository.searchArticles(_query.value) }
    }
}
