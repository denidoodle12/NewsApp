package com.compose.myapplication.ui.screen.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.compose.myapplication.ui.components.DetailTopOverlay
import com.compose.myapplication.ui.components.DropCapText
import com.compose.myapplication.ui.theme.ChronicleBlue
import com.compose.myapplication.ui.theme.ChronicleDarkNavy
import com.compose.myapplication.ui.theme.ChronicleGray100
import com.compose.myapplication.ui.theme.ChronicleGray500
import com.compose.myapplication.ui.theme.ChronicleLime
import com.compose.myapplication.ui.theme.ChronicleWhite
import com.compose.myapplication.ui.theme.DividerColor
import com.compose.myapplication.ui.theme.VerifiedBlue

/**
 * Full-screen article detail view for The Chronicle.
 *
 * Layout (top to bottom):
 * 1. Hero image (full-bleed) with [DetailTopOverlay] (back, bookmark, share icons)
 * 2. Category badge (overlapping image/content boundary)
 * 3. Article title — Playfair Display SemiBold
 * 4. Author row (avatar, name, verified badge, role, date, read time)
 * 5. Divider
 * 6. Article body with [DropCapText]
 * Bottom bar: SAVE ARTICLE (outlined, full-width) + Share (filled circle)
 *
 * Satisfies the mandatory **Halaman Detail** requirement:
 * - Shows same image and title as in list (consistent)
 * - Additional info: subtitle, content, author, authorRole, readTimeMinutes, isVerifiedSource
 *
 * @param articleId   ID of the article to display.
 * @param onBackClick Called when user taps the back button.
 * @param modifier    Optional modifier.
 */
@Composable
fun DetailScreen(
    articleId: Int,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = viewModel(factory = DetailViewModel.factory(articleId))
) {
    val article by viewModel.article.collectAsState()

    // ── Article Not Found ──────────────────────────────────────────────────────
    if (article == null) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Article not found.",
                style = MaterialTheme.typography.titleMedium,
                color = ChronicleGray500
            )
        }
        return
    }

    val a = article!!

    Scaffold(
        modifier = modifier,
        containerColor = ChronicleWhite,
        // Prevent inner Scaffold from re-applying window insets already handled by outer Scaffold
        contentWindowInsets = WindowInsets(0),
        // ── Bottom Action Bar ────────────────────────────────────────────────
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ChronicleWhite)
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = { viewModel.toggleBookmark() },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(24.dp),
                    border = androidx.compose.foundation.BorderStroke(
                        1.5.dp,
                        if (a.isBookmarked) ChronicleBlue else ChronicleDarkNavy
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = if (a.isBookmarked) ChronicleBlue else ChronicleDarkNavy
                    )
                ) {
                    Icon(
                        imageVector = if (a.isBookmarked) Icons.Filled.Bookmark
                                      else Icons.Outlined.BookmarkBorder,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (a.isBookmarked) "SAVED" else "SAVE ARTICLE",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                FilledIconButton(
                    onClick = { /* Share intent */ },
                    modifier = Modifier.size(48.dp),
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = ChronicleGray100,
                        contentColor = ChronicleDarkNavy
                    )
                ) {
                    Icon(
                        imageVector = Icons.Filled.Share,
                        contentDescription = "Share article",
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
        ) {
            // ── Hero Image + Overlay ──────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 10f)
            ) {
                Image(
                    painter = painterResource(id = a.imageRes),
                    contentDescription = a.title,
                    modifier = Modifier.matchParentSize(),
                    contentScale = ContentScale.Crop
                )

                // Action overlay (back, bookmark, share) — statusBarsPadding so icons
                // sit below the transparent status bar on the full-bleed hero.
                DetailTopOverlay(
                    isBookmarked = a.isBookmarked,
                    onBackClick = onBackClick,
                    onBookmarkClick = { viewModel.toggleBookmark() },
                    onShareClick = { /* Share */ },
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .statusBarsPadding()
                )
            }

            // ── Content ───────────────────────────────────────────────────────
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // Category badge
                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = ChronicleLime
                ) {
                    Text(
                        text = a.category,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = ChronicleDarkNavy
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Article title
                Text(
                    text = a.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = ChronicleDarkNavy,
                    overflow = TextOverflow.Clip
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Author info row
                AuthorInfoRow(
                    authorName = a.author,
                    authorRole = a.authorRole,
                    authorAvatarRes = a.authorAvatarRes,
                    publishedAt = a.publishedAt,
                    readTimeMinutes = a.readTimeMinutes,
                    isVerified = a.isVerifiedSource
                )

                Spacer(modifier = Modifier.height(16.dp))

                HorizontalDivider(color = DividerColor, thickness = 0.5.dp)

                Spacer(modifier = Modifier.height(20.dp))

                // Article body with drop cap
                DropCapText(
                    text = a.content,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

// ─── Author Info Row ───────────────────────────────────────────────────────────

/**
 * Displays author avatar, name, verified badge, role, and metadata (date + read time).
 */
@Composable
private fun AuthorInfoRow(
    authorName: String,
    authorRole: String,
    authorAvatarRes: Int,
    publishedAt: String,
    readTimeMinutes: Int,
    isVerified: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Avatar
        Image(
            painter = painterResource(id = authorAvatarRes),
            contentDescription = authorName,
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(10.dp))

        // Name + role column
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = authorName,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = ChronicleDarkNavy
                )
                if (isVerified) {
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = "Verified source",
                        tint = VerifiedBlue,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
            Text(
                text = authorRole,
                style = MaterialTheme.typography.bodySmall,
                color = ChronicleGray500
            )
        }

        // Date + read time column
        Column(horizontalAlignment = Alignment.End) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.CalendarToday,
                    contentDescription = null,
                    tint = ChronicleGray500,
                    modifier = Modifier.size(12.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = publishedAt,
                    style = MaterialTheme.typography.bodySmall,
                    color = ChronicleGray500
                )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.Timer,
                    contentDescription = null,
                    tint = ChronicleGray500,
                    modifier = Modifier.size(12.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "$readTimeMinutes min read",
                    style = MaterialTheme.typography.bodySmall,
                    color = ChronicleGray500
                )
            }
        }
    }
}
