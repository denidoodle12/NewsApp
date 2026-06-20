package com.compose.myapplication.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.compose.myapplication.ui.theme.ChronicleBlue
import com.compose.myapplication.ui.theme.ChronicleGray100
import com.compose.myapplication.ui.theme.ChronicleGray500
import com.compose.myapplication.ui.theme.ChronicleWhite

/**
 * Horizontally scrollable row of category filter chips.
 *
 * @param categories         Ordered list of category labels to display.
 * @param selectedCategory   Currently active category.
 * @param onCategorySelected Callback when user taps a chip.
 * @param modifier           Optional modifier.
 */
@Composable
fun CategoryTabRow(
    categories: List<String>,
    selectedCategory: String,
    onCategorySelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        items(
            items = categories,
            key = { it }
        ) { category ->
            val isSelected = category == selectedCategory
            Surface(
                onClick = { onCategorySelected(category) },
                shape = CircleShape,
                color = if (isSelected) ChronicleBlue else ChronicleWhite,
                border = if (isSelected) null else BorderStroke(1.dp, ChronicleGray100)
            ) {
                Text(
                    text = category,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    style = MaterialTheme.typography.labelLarge,
                    color = if (isSelected) ChronicleWhite else ChronicleGray500
                )
            }
        }
    }
}
