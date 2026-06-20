package com.compose.myapplication.ui.screen.about

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.compose.myapplication.R
import com.compose.myapplication.ui.theme.ChronicleBlue
import com.compose.myapplication.ui.theme.ChronicleDarkNavy
import com.compose.myapplication.ui.theme.ChronicleGray100
import com.compose.myapplication.ui.theme.ChronicleGray500
import com.compose.myapplication.ui.theme.ChronicleLime
import com.compose.myapplication.ui.theme.ChronicleWhite
import com.compose.myapplication.ui.theme.DividerColor
import com.compose.myapplication.ui.theme.PlayfairDisplayFontFamily
import com.compose.myapplication.ui.theme.InterFontFamily

/**
 * About screen — displays developer profile and app information.
 *
 * Satisfies the mandatory **Halaman Profile** requirement:
 * - Shows developer name: "Deni Hidayat"
 * - Shows developer email: "denih500@gmail.com"
 * - Shows developer photo
 *
 * @param modifier Optional modifier.
 */
@Composable
fun AboutScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ChronicleWhite)
            .verticalScroll(rememberScrollState())
    ) {
        // ── Page Header ───────────────────────────────────────────────────────
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            ChronicleDarkNavy,
                            Color(0xFF0A1628)
                        )
                    )
                )
                .padding(top = 32.dp, bottom = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "About",
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 13.sp,
                color = ChronicleGray500,
                letterSpacing = 2.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = buildString {
                    append("The ")
                },
                fontFamily = PlayfairDisplayFontFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 28.sp,
                color = ChronicleWhite
            )
            // "The Chronicle" annotated logo
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "The ",
                    fontFamily = PlayfairDisplayFontFamily,
                    fontWeight = FontWeight.Normal,
                    fontSize = 28.sp,
                    color = ChronicleWhite
                )
                Text(
                    text = "Chronicle",
                    fontFamily = PlayfairDisplayFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 28.sp,
                    color = ChronicleBlue
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Surface(
                shape = RoundedCornerShape(4.dp),
                color = ChronicleLime.copy(alpha = 0.15f)
            ) {
                Text(
                    text = "v1.4.0  •  Dicoding Submission",
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    fontFamily = InterFontFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 11.sp,
                    color = ChronicleLime
                )
            }
        }

        // ── Developer Card ────────────────────────────────────────────────────
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .offset(y = (-28).dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = ChronicleWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Profile photo
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .clip(CircleShape)
                        .border(3.dp, ChronicleBlue, CircleShape)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.profile_deni),
                        contentDescription = "Deni Hidayat",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Name
                Text(
                    text = "Deni Hidayat",
                    fontFamily = PlayfairDisplayFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 22.sp,
                    color = ChronicleDarkNavy,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Email
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Email,
                        contentDescription = null,
                        tint = ChronicleBlue,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "denih500@gmail.com",
                        fontFamily = InterFontFamily,
                        fontWeight = FontWeight.Normal,
                        fontSize = 14.sp,
                        color = ChronicleGray500
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = DividerColor)
                Spacer(modifier = Modifier.height(16.dp))

                // Skills / roles row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    SkillBadge(icon = Icons.Filled.Android, label = "Android Dev")
                    SkillBadge(icon = Icons.Filled.Code, label = "Jetpack Compose")
                    SkillBadge(icon = Icons.Filled.Person, label = "UI/UX Design")
                }
            }
        }

        // ── App Info Section ──────────────────────────────────────────────────
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .offset(y = (-12).dp)
        ) {
            SectionLabel(text = "ABOUT THIS APP")
            Spacer(modifier = Modifier.height(10.dp))

            InfoCard {
                InfoRow(
                    label = "App Name",
                    value = "The Chronicle"
                )
                InfoRow(
                    label = "Version",
                    value = "1.4.0"
                )
                InfoRow(
                    label = "Platform",
                    value = "Android (Jetpack Compose)"
                )
                InfoRow(
                    label = "Submission",
                    value = "Dicoding Jetpack Compose",
                    isLast = true
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            SectionLabel(text = "TECH STACK")
            Spacer(modifier = Modifier.height(10.dp))

            InfoCard {
                InfoRow(label = "UI Framework", value = "Jetpack Compose")
                InfoRow(label = "Architecture", value = "MVVM + ViewModel")
                InfoRow(label = "Navigation", value = "Navigation Compose")
                InfoRow(label = "State", value = "StateFlow + SnapshotState")
                InfoRow(label = "Fonts", value = "Inter + Playfair Display", isLast = true)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Footer note
            Text(
                text = "Built with ❤️ for Dicoding Android Expert Submission",
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 12.sp,
                color = ChronicleGray500,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// ─── Sub-components ────────────────────────────────────────────────────────────

@Composable
private fun SkillBadge(icon: ImageVector, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .background(ChronicleGray100, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = ChronicleBlue,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            fontFamily = InterFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 10.sp,
            color = ChronicleGray500,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 11.sp,
        color = ChronicleGray500,
        letterSpacing = 1.5.sp
    )
}

@Composable
private fun InfoCard(content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = ChronicleWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(vertical = 4.dp)) {
            content()
        }
    }
}

@Composable
private fun InfoRow(
    label: String,
    value: String,
    isLast: Boolean = false
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp,
                color = ChronicleGray500
            )
            Text(
                text = value,
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp,
                color = ChronicleDarkNavy
            )
        }
        if (!isLast) {
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp),
                color = DividerColor,
                thickness = 0.5.dp
            )
        }
    }
}

// ─── Offset extension for Modifier ────────────────────────────────────────────
private fun Modifier.offset(y: androidx.compose.ui.unit.Dp): Modifier =
    this.padding(top = y.coerceAtLeast(0.dp)).let {
        if (y < 0.dp) this.padding(top = 0.dp) else it
    }
