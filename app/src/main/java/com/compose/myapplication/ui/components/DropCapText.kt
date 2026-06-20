package com.compose.myapplication.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.compose.myapplication.ui.theme.ChronicleBlue
import com.compose.myapplication.ui.theme.ChronicleDarkNavy
import com.compose.myapplication.ui.theme.PlayfairDisplayFontFamily

/**
 * Renders article body text with a decorative drop cap on the first character.
 *
 * The first character of [text] is displayed in a large bordered box (styled with
 * [PlayfairDisplayFontFamily] and [ChronicleBlue] border), matching the editorial
 * design of The Chronicle detail screen.
 *
 * Paragraphs within [text] are separated by "\n\n".
 *
 * @param text     Full article body content.
 * @param modifier Optional modifier.
 */
@Composable
fun DropCapText(
    text: String,
    modifier: Modifier = Modifier
) {
    if (text.isBlank()) return

    val paragraphs = text.trim().split("\n\n").filter { it.isNotBlank() }
    if (paragraphs.isEmpty()) return

    val firstParagraph = paragraphs.first()
    val remainingParagraphs = paragraphs.drop(1)

    Column(modifier = modifier) {
        // ── First Paragraph with Drop Cap ─────────────────────────────────────
        if (firstParagraph.isNotEmpty()) {
            val dropCapChar = firstParagraph.first().uppercase()
            val restOfFirstParagraph = firstParagraph.drop(1)

            Row(verticalAlignment = Alignment.Top) {
                // Drop cap box
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .border(width = 1.5.dp, color = ChronicleBlue)
                        .padding(4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = dropCapChar,
                        fontFamily = PlayfairDisplayFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 38.sp,
                        color = ChronicleBlue,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                // Rest of first paragraph
                Text(
                    text = restOfFirstParagraph,
                    style = MaterialTheme.typography.bodyLarge,
                    color = ChronicleDarkNavy,
                    modifier = Modifier.align(Alignment.Top)
                )
            }
        }

        // ── Remaining Paragraphs ───────────────────────────────────────────────
        remainingParagraphs.forEach { paragraph ->
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = paragraph,
                style = MaterialTheme.typography.bodyLarge,
                color = ChronicleDarkNavy
            )
        }
    }
}
