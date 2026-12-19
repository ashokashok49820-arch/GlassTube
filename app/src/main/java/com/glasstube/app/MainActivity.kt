
package com.glasstube.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF080B12)
private val Glass = Color(0x1FFFFFFF)
private val GlassLine = Color(0x35FFFFFF)
private val Accent = Color(0xFF9B8CFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GlassTubeApp()
        }
    }
}

@Composable
private fun GlassTubeApp() {
    var selected by remember { mutableIntStateOf(0) }

    val tabs = listOf(
        TabItem("Home", Icons.Filled.Home),
        TabItem("Movies", Icons.Filled.Movie),
        TabItem("Series", Icons.Filled.Tv),
        TabItem("MeeTube", Icons.Filled.PlayCircle),
        TabItem("MeeTune", Icons.Filled.MusicNote)
    )

    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF17152B),
                            Night,
                            Color(0xFF080D18)
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {

                Text(
                    text = "GLASSTUBE",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 3.sp
                )

                Spacer(Modifier.height(28.dp))

                Text(
                    text = tabs[selected].label,
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text = "Your entertainment, in one glass.",
                    color = Color(0xFFB8B8C8),
                    fontSize = 14.sp
                )

                Spacer(Modifier.height(24.dp))

                GlassPanel {
                    Text(
                        text = when (selected) {
                            0 -> "Your next favourite starts here."
                            1 -> "Movies will live here."
                            2 -> "Series will live here."
                            3 -> "MeeTube video space."
                            else -> "MeeTune music space."
                        },
                        color = Color.White,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = "Foundation preview • More features coming next",
                        color = Color(0xFFB8B8C8),
                        fontSize = 12.sp
                    )
                }

                Spacer(Modifier.weight(1f))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Glass,
                            RoundedCornerShape(28.dp)
                        )
                        .border(
                            1.dp,
                            GlassLine,
                            RoundedCornerShape(28.dp)
                        )
                        .padding(
                            horizontal = 2.dp,
                            vertical = 8.dp
                        ),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    tabs.forEachIndexed { index, item ->
                        TextButton(
                            onClick = { selected = index },
                            shape = RoundedCornerShape(20.dp),
                            contentPadding = PaddingValues(
                                horizontal = 4.dp,
                                vertical = 5.dp
                            )
                        ) {
                            Column(
                                horizontalAlignment =
                                    Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.label,
                                    tint = if (selected == index) {
                                        Accent
                                    } else {
                                        Color(0xFFB8B8C8)
                                    },
                                    modifier = Modifier.size(20.dp)
                                )

                                Text(
                                    text = item.label,
                                    color = if (selected == index) {
                                        Color.White
                                    } else {
                                        Color(0xFFB8B8C8)
                                    },
                                    fontSize = 9.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GlassPanel(
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        color = Glass,
        shape = RoundedCornerShape(26.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                GlassLine,
                RoundedCornerShape(26.dp)
            )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            content = content
        )
    }
}

private data class TabItem(
    val label: String,
    val icon: ImageVector
)
