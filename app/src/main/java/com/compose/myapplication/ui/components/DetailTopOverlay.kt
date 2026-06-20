package com.compose.myapplication.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Transparent action overlay rendered on top of the hero image in [DetailScreen].
 *
 * Layout: [← Back] .............. [🔖 Bookmark] [🔗 Share]
 *
 * All icon buttons have a semi-transparent dark scrim circle for legibility
 * against any image content.
 *
 * @param isBookmarked    Whether the article is currently saved.
 * @param onBackClick     Called when back arrow is tapped.
 * @param onBookmarkClick Called when bookmark icon is tapped.
 * @param onShareClick    Called when share icon is tapped.
 * @param modifier        Optional modifier.
 */
@Composable
fun DetailTopOverlay(
    isBookmarked: Boolean,
    onBackClick: () -> Unit,
    onBookmarkClick: () -> Unit,
    onShareClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Back button
        OverlayIconButton(
            onClick = onBackClick,
            contentDescription = "Go back"
        ) {
            Icon(
                imageVector = Icons.Filled.ArrowBack,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Bookmark button
        OverlayIconButton(
            onClick = onBookmarkClick,
            contentDescription = if (isBookmarked) "Remove bookmark" else "Save article"
        ) {
            Icon(
                imageVector = if (isBookmarked) Icons.Filled.Bookmark
                              else Icons.Outlined.BookmarkBorder,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.size(8.dp))

        // Share button
        OverlayIconButton(
            onClick = onShareClick,
            contentDescription = "Share article"
        ) {
            Icon(
                imageVector = Icons.Filled.Share,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

/**
 * Icon button with a semi-transparent dark scrim background for image overlays.
 */
@Composable
private fun OverlayIconButton(
    onClick: () -> Unit,
    contentDescription: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .size(38.dp)
            .background(Color.Black.copy(alpha = 0.35f), shape = CircleShape),
        contentAlignment = Alignment.Center
    ) {
        IconButton(
            onClick = onClick,
            modifier = Modifier.size(38.dp)
        ) {
            content()
        }
    }
}
