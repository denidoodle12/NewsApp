package com.compose.myapplication.model

/**
 * Represents a news article in The Chronicle app.
 *
 * @param id             Unique identifier for the article.
 * @param title          Main headline shown in both list and detail.
 * @param subtitle       Brief summary shown only on detail screen.
 * @param source         Publication/outlet name (e.g. "Warp Reader").
 * @param author         Full name of the journalist/writer.
 * @param authorRole     Role/title of the author (e.g. "Senior Correspondent").
 * @param authorAvatarRes Drawable resource ID for author's avatar image.
 * @param category       News category tag (e.g. "TECH", "WORLD").
 * @param imageRes       Drawable resource ID for the article hero image.
 * @param content        Full article body text shown only on detail screen.
 * @param publishedAt    Human-readable publish time (e.g. "2 hours ago").
 * @param viewCount      Formatted view count string (e.g. "24.1k views").
 * @param readTimeMinutes Estimated reading time in minutes.
 * @param isVerifiedSource Whether the source has verified status.
 * @param isBookmarked   Whether the article has been saved by the user.
 */
data class Article(
    val id: Int,
    val title: String,
    val subtitle: String,
    val source: String,
    val author: String,
    val authorRole: String,
    val authorAvatarRes: Int,
    val category: String,
    val imageRes: Int,
    val content: String,
    val publishedAt: String,
    val viewCount: String,
    val readTimeMinutes: Int,
    val isVerifiedSource: Boolean,
    val isBookmarked: Boolean = false
)
