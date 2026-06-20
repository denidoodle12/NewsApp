package com.compose.myapplication.ui.screen.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.compose.myapplication.R
import com.compose.myapplication.ui.components.ArticleListItem
import com.compose.myapplication.ui.components.CategoryTabRow
import com.compose.myapplication.ui.components.FeaturedArticleCard
import com.compose.myapplication.ui.theme.ChronicleBlue
import com.compose.myapplication.ui.theme.ChronicleDarkNavy
import com.compose.myapplication.ui.theme.ChronicleGray500
import com.compose.myapplication.ui.theme.ChronicleWhite
import com.compose.myapplication.ui.theme.PlayfairDisplayFontFamily

/**
 * Home screen — the main article feed for The Chronicle.
 *
 * Displays:
 * - Custom top bar with "The Chronicle" logo + user avatar
 * - Horizontally scrollable category tabs
 * - Featured hero article card (first item)
 * - "Top Stories Today" section with remaining articles in a [LazyColumn]
 *
 * @param onArticleClick Called with [Article.id] when any article is tapped.
 * @param modifier       Optional modifier.
 */
@Composable
fun HomeScreen(
    onArticleClick: (Int) -> Unit,
    contentPadding: PaddingValues = PaddingValues(),
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel()
) {
    val articles by viewModel.articles.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()

    val featuredArticle = articles.firstOrNull()
    val listArticles = if (articles.size > 1) articles.drop(1) else emptyList()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(ChronicleWhite),
        contentPadding = contentPadding
    ) {
        // ── Top Bar ───────────────────────────────────────────────────────────
        item {
            HomeTopBar(modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp))
        }

        // ── Category Tabs ─────────────────────────────────────────────────────
        item {
            CategoryTabRow(
                categories = viewModel.categories,
                selectedCategory = selectedCategory,
                onCategorySelected = viewModel::selectCategory,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        // ── Featured Hero Card ────────────────────────────────────────────────
        featuredArticle?.let { article ->
            item(key = "featured_${article.id}") {
                FeaturedArticleCard(
                    title = article.title,
                    source = article.source,
                    category = article.category,
                    imageRes = article.imageRes,
                    publishedAt = article.publishedAt,
                    onClick = { onArticleClick(article.id) },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(20.dp))
            }
        }

        // ── Section Header ────────────────────────────────────────────────────
        if (listArticles.isNotEmpty()) {
            item {
                SectionHeader(
                    title = "TOP STORIES TODAY",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }

        // ── Article List ──────────────────────────────────────────────────────
        if (listArticles.isNotEmpty()) {
            items(
                items = listArticles,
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
                    onShareClick = { /* Share intent — Phase 7 */ },
                    onClick = { onArticleClick(article.id) }
                )
            }
        }

        // ── Empty State ───────────────────────────────────────────────────────
        if (articles.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "No articles in this category",
                            style = MaterialTheme.typography.titleMedium,
                            color = ChronicleDarkNavy
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Try selecting a different category above.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ChronicleGray500
                        )
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

// ─── Sub-components ────────────────────────────────────────────────────────────

/**
 * "The Chronicle" custom top bar with annotated logo text and user avatar.
 */
@Composable
private fun HomeTopBar(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Logo: "The" + "Chronicle" (blue)
        Text(
            text = buildAnnotatedString {
                withStyle(
                    SpanStyle(
                        fontFamily = PlayfairDisplayFontFamily,
                        fontWeight = FontWeight.Normal,
                        color = ChronicleDarkNavy
                    )
                ) { append("The ") }
                withStyle(
                    SpanStyle(
                        fontFamily = PlayfairDisplayFontFamily,
                        fontWeight = FontWeight.SemiBold,
                        color = ChronicleBlue
                    )
                ) { append("Chronicle") }
            },
            style = MaterialTheme.typography.headlineMedium
        )

        // User avatar
        Image(
            painter = painterResource(id = R.drawable.avatar_placeholder),
            contentDescription = "User profile",
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
    }
}

/**
 * Section header row with fire emoji, section [title], and an optional "See All" button.
 */
@Composable
private fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    onSeeAllClick: (() -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "🔥",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 1.sp
                ),
                color = ChronicleDarkNavy
            )
        }
        if (onSeeAllClick != null) {
            TextButton(onClick = onSeeAllClick) {
                Text(
                    text = "See All",
                    style = MaterialTheme.typography.labelLarge,
                    color = ChronicleBlue
                )
            }
        }
    }
}

// ─── Extension for sp in non-TextStyle context ────────────────────────────────
private val Int.sp get() = this.toFloat().sp
private val Float.sp get() = androidx.compose.ui.unit.TextUnit(this, androidx.compose.ui.unit.TextUnitType.Sp)
