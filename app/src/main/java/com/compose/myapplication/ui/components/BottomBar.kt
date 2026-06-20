package com.compose.myapplication.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.compose.myapplication.navigation.Screen
import com.compose.myapplication.ui.theme.ChronicleBlue
import com.compose.myapplication.ui.theme.ChronicleGray500
import com.compose.myapplication.ui.theme.ChronicleWhite
import com.compose.myapplication.ui.theme.DividerColor

// ─── Nav Item Model ────────────────────────────────────────────────────────────

private data class BottomNavItem(
    val screen: Screen,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val navItems = listOf(
    BottomNavItem(Screen.Home, "Home", Icons.Filled.Home, Icons.Outlined.Home),
    BottomNavItem(Screen.Search, "Search", Icons.Filled.Search, Icons.Outlined.Search),
    BottomNavItem(Screen.Library, "Library", Icons.Filled.Bookmark, Icons.Outlined.BookmarkBorder),
    BottomNavItem(Screen.About, "About", Icons.Filled.Person, Icons.Outlined.Person)
)

// ─── Bottom Navigation Bar ─────────────────────────────────────────────────────

/**
 * App bottom navigation bar with 4 tabs: Home, Search, Library, About.
 *
 * @param currentRoute  Active destination route string.
 * @param bookmarkCount Number of saved articles. Shown as badge on Library tab.
 * @param onNavigate    Callback when a tab is selected.
 * @param visible       Controls animated show/hide (hidden on detail screen).
 * @param modifier      Optional modifier.
 */
@Composable
fun BottomBar(
    currentRoute: String,
    bookmarkCount: Int,
    onNavigate: (Screen) -> Unit,
    visible: Boolean = true,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
        exit = slideOutVertically(targetOffsetY = { it }) + fadeOut()
    ) {
        NavigationBar(
            modifier = modifier.height(64.dp),
            containerColor = ChronicleWhite,
            tonalElevation = 0.dp
        ) {
            navItems.forEach { item ->
                val isSelected = currentRoute == item.screen.route

                NavigationBarItem(
                    selected = isSelected,
                    onClick = { onNavigate(item.screen) },
                    icon = {
                        if (item.screen == Screen.Library && bookmarkCount > 0) {
                            BadgedBox(
                                badge = {
                                    Badge(
                                        containerColor = ChronicleBlue,
                                        contentColor = ChronicleWhite
                                    ) {
                                        Text(
                                            text = bookmarkCount.toString(),
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            }
                        } else {
                            Icon(
                                imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = item.label
                            )
                        }
                    },
                    label = {
                        Text(
                            text = item.label,
                            style = MaterialTheme.typography.labelSmall
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = ChronicleBlue,
                        selectedTextColor = ChronicleBlue,
                        unselectedIconColor = ChronicleGray500,
                        unselectedTextColor = ChronicleGray500,
                        indicatorColor = DividerColor
                    )
                )
            }
        }
    }
}
