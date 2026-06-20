package com.compose.myapplication.ui.screen.search

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.compose.myapplication.ui.components.ArticleListItem
import com.compose.myapplication.ui.theme.ChronicleBlue
import com.compose.myapplication.ui.theme.ChronicleDarkNavy
import com.compose.myapplication.ui.theme.ChronicleGray100
import com.compose.myapplication.ui.theme.ChronicleGray500
import com.compose.myapplication.ui.theme.ChronicleWhite

/**
 * Search screen — keyword search across all articles with trending suggestions.
 *
 * Satisfies the mandatory **Pencarian** requirement:
 * - Text field for keyword input
 * - Results update live as user types
 * - Shows all articles when query is empty (browse state)
 *
 * @param onArticleClick Called with [Article.id] when an article is tapped.
 * @param modifier       Optional modifier.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SearchScreen(
    onArticleClick: (Int) -> Unit,
    contentPadding: PaddingValues = PaddingValues(),
    modifier: Modifier = Modifier,
    viewModel: SearchViewModel = viewModel()
) {
    val query by viewModel.query.collectAsState()
    val results by viewModel.results.collectAsState()
    val focusManager = LocalFocusManager.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ChronicleWhite)
            .padding(top = contentPadding.calculateTopPadding())
    ) {
        // ── Top Bar ───────────────────────────────────────────────────────────
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(ChronicleWhite)
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            Text(
                text = "Search",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold,
                color = ChronicleDarkNavy
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Search field
            OutlinedTextField(
                value = query,
                onValueChange = { viewModel.search(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(
                        text = "Search articles...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ChronicleGray500
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = "Search",
                        tint = if (query.isNotEmpty()) ChronicleBlue else ChronicleGray500,
                        modifier = Modifier.size(20.dp)
                    )
                },
                trailingIcon = {
                    AnimatedVisibility(
                        visible = query.isNotEmpty(),
                        enter = fadeIn(),
                        exit = fadeOut()
                    ) {
                        IconButton(onClick = {
                            viewModel.clearQuery()
                            focusManager.clearFocus()
                        }) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Clear search",
                                tint = ChronicleGray500,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ChronicleBlue,
                    unfocusedBorderColor = ChronicleGray100,
                    focusedContainerColor = ChronicleWhite,
                    unfocusedContainerColor = ChronicleGray100
                ),
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyMedium.copy(color = ChronicleDarkNavy),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = {
                    focusManager.clearFocus()
                })
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = contentPadding.calculateBottomPadding())
        ) {
            // ── Trending Suggestions (shown when query is empty) ───────────────
            if (query.isBlank()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.TrendingUp,
                                contentDescription = null,
                                tint = ChronicleBlue,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.size(6.dp))
                            Text(
                                text = "TRENDING TOPICS",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = ChronicleDarkNavy,
                                letterSpacing = androidx.compose.ui.unit.TextUnit(
                                    1.5f, androidx.compose.ui.unit.TextUnitType.Sp
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            viewModel.suggestions.forEach { suggestion ->
                                SuggestionChip(
                                    text = suggestion,
                                    onClick = { viewModel.search(suggestion) }
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "ALL ARTICLES",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = ChronicleDarkNavy,
                                letterSpacing = androidx.compose.ui.unit.TextUnit(
                                    1.5f, androidx.compose.ui.unit.TextUnitType.Sp
                                )
                            )
                            Text(
                                text = "${results.size} articles",
                                style = MaterialTheme.typography.bodySmall,
                                color = ChronicleGray500
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }

            // ── Results Count (shown when searching) ──────────────────────────
            if (query.isNotBlank()) {
                item {
                    Text(
                        text = if (results.isEmpty()) "No results for \"$query\""
                               else "${results.size} results for \"$query\"",
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = ChronicleGray500
                    )
                }
            }

            // ── Article Results ───────────────────────────────────────────────
            if (results.isNotEmpty()) {
                items(
                    items = results,
                    key = { article -> article.id }
                ) { article ->
                    ArticleListItem(
                        title = article.title,
                        source = article.source,
                        category = article.category,
                        imageRes = article.imageRes,
                        publishedAt = article.publishedAt,
                        viewCount = article.viewCount,
                        isBookmarked = article.isBookmarked,
                        isVerified = article.isVerifiedSource,
                        onBookmarkClick = { viewModel.toggleBookmark(article.id) },
                        onShareClick = { },
                        onClick = { onArticleClick(article.id) }
                    )
                }
            }

            // ── Empty Search State ────────────────────────────────────────────
            if (results.isEmpty() && query.isNotBlank()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = null,
                                tint = ChronicleGray100,
                                modifier = Modifier.size(64.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "No articles found",
                                style = MaterialTheme.typography.titleMedium,
                                color = ChronicleDarkNavy,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Try a different keyword or browse\nby category on the Home screen.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = ChronicleGray500,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

// ─── Suggestion Chip ───────────────────────────────────────────────────────────

@Composable
private fun SuggestionChip(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = CircleShape,
        color = ChronicleGray100
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.TrendingUp,
                contentDescription = null,
                tint = ChronicleBlue,
                modifier = Modifier.size(12.dp)
            )
            Spacer(modifier = Modifier.size(6.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium,
                color = ChronicleDarkNavy
            )
        }
    }
}
