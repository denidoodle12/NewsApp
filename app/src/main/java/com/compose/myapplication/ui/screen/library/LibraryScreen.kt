package com.compose.myapplication.ui.screen.library

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkRemove
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.compose.myapplication.ui.theme.ChronicleBlue
import com.compose.myapplication.ui.theme.ChronicleDarkNavy
import com.compose.myapplication.ui.theme.ChronicleGray100
import com.compose.myapplication.ui.theme.ChronicleGray500
import com.compose.myapplication.ui.theme.ChronicleLime
import com.compose.myapplication.ui.theme.ChronicleWhite
import com.compose.myapplication.ui.theme.DividerColor
import androidx.compose.material3.HorizontalDivider

/**
 * Library screen — displays all bookmarked articles.
 *
 * Satisfies the optional **Menyimpan Berita** requirement:
 * - Shows list of saved/bookmarked articles
 * - Allows removing individual bookmarks (swipe or button)
 *
 * The list refreshes via [LaunchedEffect] whenever the screen is composed,
 * ensuring newly bookmarked articles from the Detail screen appear immediately.
 *
 * @param onArticleClick Called with [Article.id] when an article row is tapped.
 * @param modifier       Optional modifier.
 */
@Composable
fun LibraryScreen(
    onArticleClick: (Int) -> Unit,
    contentPadding: PaddingValues = PaddingValues(),
    modifier: Modifier = Modifier,
    viewModel: LibraryViewModel = viewModel()
) {
    val bookmarkedArticles by viewModel.bookmarkedArticles.collectAsState()

    // Refresh whenever this screen is (re)entered after bookmarking from detail
    LaunchedEffect(Unit) {
        viewModel.refresh()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ChronicleWhite)
            .padding(top = contentPadding.calculateTopPadding())
    ) {
        // ── Header ────────────────────────────────────────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "My Library",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = ChronicleDarkNavy
                )
                Text(
                    text = "${bookmarkedArticles.size} saved articles",
                    style = MaterialTheme.typography.bodySmall,
                    color = ChronicleGray500
                )
            }
            if (bookmarkedArticles.isNotEmpty()) {
                Icon(
                    imageVector = Icons.Filled.Bookmark,
                    contentDescription = null,
                    tint = ChronicleBlue,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        HorizontalDivider(color = DividerColor, thickness = 0.5.dp)

        // ── Content ───────────────────────────────────────────────────────────
        if (bookmarkedArticles.isEmpty()) {
            // Empty state
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.BookmarkBorder,
                        contentDescription = null,
                        tint = ChronicleGray100,
                        modifier = Modifier.size(72.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Your library is empty",
                        style = MaterialTheme.typography.titleMedium,
                        color = ChronicleDarkNavy,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Save articles from the Home or Detail screen\nand they'll appear here.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ChronicleGray500,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = contentPadding.calculateBottomPadding())
            ) {
                items(
                    items = bookmarkedArticles,
                    key = { article -> article.id }
                ) { article ->
                    LibraryArticleItem(
                        title = article.title,
                        source = article.source,
                        category = article.category,
                        imageRes = article.imageRes,
                        publishedAt = article.publishedAt,
                        readTimeMinutes = article.readTimeMinutes,
                        onRemoveBookmark = { viewModel.removeBookmark(article.id) },
                        onShareClick = { },
                        onClick = { onArticleClick(article.id) }
                    )
                }
                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

// ─── Library Article Item ──────────────────────────────────────────────────────

/**
 * Article card for the Library screen — slightly more spacious than [ArticleListItem],
 * with a prominent remove-bookmark action.
 */
@Composable
private fun LibraryArticleItem(
    title: String,
    source: String,
    category: String,
    imageRes: Int,
    publishedAt: String,
    readTimeMinutes: Int,
    onRemoveBookmark: () -> Unit,
    onShareClick: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = ChronicleWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Thumbnail
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                // Category badge
                androidx.compose.material3.Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = ChronicleLime.copy(alpha = 0.3f)
                ) {
                    Text(
                        text = category,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = ChronicleDarkNavy
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Title
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = ChronicleDarkNavy,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Source + meta + actions
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = source,
                            style = MaterialTheme.typography.bodySmall,
                            color = ChronicleGray500
                        )
                        Text(
                            text = "$publishedAt  ·  $readTimeMinutes min",
                            style = MaterialTheme.typography.bodySmall,
                            color = ChronicleGray500
                        )
                    }

                    // Remove bookmark
                    IconButton(
                        onClick = onRemoveBookmark,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.BookmarkRemove,
                            contentDescription = "Remove from library",
                            tint = ChronicleBlue,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    // Share
                    IconButton(
                        onClick = onShareClick,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Share,
                            contentDescription = "Share article",
                            tint = ChronicleGray500,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}
