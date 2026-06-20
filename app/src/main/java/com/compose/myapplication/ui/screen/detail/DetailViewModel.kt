package com.compose.myapplication.ui.screen.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.compose.myapplication.data.ArticleRepository
import com.compose.myapplication.model.Article
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel for [DetailScreen].
 *
 * Scoped to a specific article via [articleId]. Manages bookmark state
 * and exposes a refreshed [Article] whenever the bookmark is toggled.
 *
 * @param articleId The ID of the article to display.
 */
class DetailViewModel(private val articleId: Int) : ViewModel() {

    private val repository = ArticleRepository.getInstance()

    private val _article = MutableStateFlow<Article?>(null)
    val article: StateFlow<Article?> = _article.asStateFlow()

    init {
        loadArticle()
    }

    /** Toggles bookmark state and refreshes the article state. */
    fun toggleBookmark() {
        repository.toggleBookmark(articleId)
        loadArticle()
    }

    private fun loadArticle() {
        _article.update { repository.getArticleById(articleId) }
    }

    // ─── Factory ───────────────────────────────────────────────────────────────

    companion object {
        /**
         * Returns a [ViewModelProvider.Factory] that creates [DetailViewModel]
         * with the given [articleId].
         */
        fun factory(articleId: Int): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T =
                    DetailViewModel(articleId) as T
            }
    }
}
