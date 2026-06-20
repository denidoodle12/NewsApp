package com.compose.myapplication.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.compose.myapplication.ui.theme.ChronicleBlue
import com.compose.myapplication.ui.theme.ChronicleDarkNavy
import com.compose.myapplication.ui.theme.ChronicleGray500
import com.compose.myapplication.ui.theme.DividerColor
import com.compose.myapplication.ui.theme.VerifiedBlue

/**
 * Compact article list item showing a thumbnail + metadata.
 *
 * Displayed in the "Top Stories Today" section of [HomeScreen] and
 * in search results.
 *
 * Parameters are all primitives — no object passing per best-practice.
 *
 * @param title           Article headline.
 * @param source          Publication name.
 * @param category        Category label (e.g. "WORLD").
 * @param imageRes        Drawable resource ID for thumbnail.
 * @param publishedAt     Human-readable publish time.
 * @param viewCount       Formatted view count string (e.g. "24.1k views").
 * @param isBookmarked    Whether bookmark icon is filled.
 * @param isVerified      Whether verified badge is shown next to source.
 * @param onBookmarkClick Called when bookmark icon is tapped.
 * @param onShareClick    Called when share icon is tapped.
 * @param onClick         Called when the item row is tapped.
 * @param modifier        Optional modifier.
 */
@Composable
fun ArticleListItem(
    title: String,
    source: String,
    category: String,
    imageRes: Int,
    publishedAt: String,
    viewCount: String,
    isBookmarked: Boolean,
    isVerified: Boolean,
    onBookmarkClick: () -> Unit,
    onShareClick: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.Top
        ) {
            // ── Thumbnail ─────────────────────────────────────────────────────
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier
                    .size(90.dp)
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            // ── Text + Actions Column ─────────────────────────────────────────
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Category • Source • Verified
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = category,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = ChronicleBlue
                    )
                    Text(
                        text = "  ·  ",
                        style = MaterialTheme.typography.labelSmall,
                        color = ChronicleGray500
                    )
                    Text(
                        text = source,
                        style = MaterialTheme.typography.labelSmall,
                        color = ChronicleGray500,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    if (isVerified) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Filled.Check,
                            contentDescription = "Verified source",
                            tint = VerifiedBlue,
                            modifier = Modifier.size(12.dp)
                        )
                    }
                }

                // Title
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = ChronicleDarkNavy,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )

                // Timestamp • Views + Actions
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$publishedAt  ·  $viewCount",
                        style = MaterialTheme.typography.bodySmall,
                        color = ChronicleGray500,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = onBookmarkClick,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark
                                          else Icons.Outlined.BookmarkBorder,
                            contentDescription = if (isBookmarked) "Remove bookmark" else "Save article",
                            tint = if (isBookmarked) ChronicleBlue else ChronicleGray500,
                            modifier = Modifier.size(18.dp)
                        )
                    }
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

        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            color = DividerColor,
            thickness = 0.5.dp
        )
    }
}
