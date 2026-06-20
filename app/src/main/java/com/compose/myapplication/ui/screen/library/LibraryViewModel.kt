package com.compose.myapplication.ui.screen.library

import androidx.lifecycle.ViewModel
import com.compose.myapplication.data.ArticleRepository
import com.compose.myapplication.model.Article
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel for [LibraryScreen].
 *
 * Exposes the list of bookmarked articles and provides remove-bookmark action.
 * The list is refreshed each time a bookmark is removed so the UI stays in sync.
 */
class LibraryViewModel : ViewModel() {

    private val repository = ArticleRepository.getInstance()

    private val _bookmarkedArticles = MutableStateFlow<List<Article>>(emptyList())
    val bookmarkedArticles: StateFlow<List<Article>> = _bookmarkedArticles.asStateFlow()

    init {
        refresh()
    }

    /** Refreshes the bookmarked articles list from repository. */
    fun refresh() {
        _bookmarkedArticles.update { repository.getBookmarkedArticles() }
    }

    /**
     * Removes the article with [articleId] from bookmarks
     * and refreshes the displayed list.
     */
    fun removeBookmark(articleId: Int) {
        repository.removeBookmark(articleId)
        refresh()
    }
}
