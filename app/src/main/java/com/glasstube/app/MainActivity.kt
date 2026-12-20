
package com.glasstube.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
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
private val Muted = Color(0xFFB8B8C8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GlassTubeApp()
        }
    }
}

private data class TabItem(
    val label: String,
    val icon: ImageVector
)

@Composable
private fun GlassTubeApp() {
    var selected by remember { mutableIntStateOf(0) }
    var searchText by remember { mutableStateOf("") }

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
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 18.dp)
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    Spacer(Modifier.height(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "GLASSTUBE",
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 3.sp
                        )

                        Spacer(Modifier.weight(1f))

                        Icon(
                            imageVector = Icons.Filled.Settings,
                            contentDescription = "Settings",
                            tint = Muted,
                            modifier = Modifier.size(23.dp)
                        )
                    }

                    Spacer(Modifier.height(24.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Glass,
                                RoundedCornerShape(18.dp)
                            )
                            .border(
                                1.dp,
                                GlassLine,
                                RoundedCornerShape(18.dp)
                            )
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Filled.Search,
                            contentDescription = "Search",
                            tint = Muted
                        )

                        Spacer(Modifier.width(10.dp))

                        BasicTextField(
                            value = searchText,
                            onValueChange = { searchText = it },
                            singleLine = true,
                            textStyle = androidx.compose.ui.text.TextStyle(
                                color = Color.White,
                                fontSize = 14.sp
                            ),
                            decorationBox = { innerTextField ->
                                Box {
                                    if (searchText.isEmpty()) {
                                        Text(
                                            "Search movies, series, music...",
                                            color = Muted,
                                            fontSize = 14.sp
                                        )
                                    }
                                    innerTextField()
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Spacer(Modifier.height(28.dp))

                    Text(
                        "Your entertainment,",
                        color = Color.White,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Text(
                        "in one glass.",
                        color = Accent,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(Modifier.height(22.dp))

                    GlassPanel {
                        Text(
                            "FEATURED SPACE",
                            color = Accent,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 2.sp
                        )

                        Spacer(Modifier.height(16.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(145.dp)
                                .background(
                                    Brush.linearGradient(
                                        listOf(
                                            Color(0xFF443B78),
                                            Color(0xFF171C36),
                                            Color(0xFF101522)
                                        )
                                    ),
                                    RoundedCornerShape(20.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Filled.PlayCircle,
                                contentDescription = "Featured",
                                tint = Color.White,
                                modifier = Modifier.size(65.dp)
                            )
                        }

                        Spacer(Modifier.height(16.dp))

                        Text(
                            "Watch • Enjoy • Explore",
                            color = Color.White,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(6.dp))

                        Text(
                            "Your next favourite starts here.",
                            color = Muted,
                            fontSize = 13.sp
                        )

                        Spacer(Modifier.height(12.dp))

                        TextButton(
                            onClick = { selected = 1 }
                        ) {
                            Text(
                                "Explore movies  →",
                                color = Accent,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(Modifier.height(26.dp))

                    Text(
                        "Explore Categories",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.horizontalScroll(
                            rememberScrollState()
                        ),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        CategoryCard(
                            "Movies",
                            Icons.Filled.Movie,
                            Color(0xFF6C5CE7)
                        )
                        CategoryCard(
                            "Series",
                            Icons.Filled.Tv,
                            Color(0xFF3276B8)
                        )
                        CategoryCard(
                            "Anime",
                            Icons.Filled.Star,
                            Color(0xFFB05CCB)
                        )
                        CategoryCard(
                            "MeeTube",
                            Icons.Filled.PlayCircle,
                            Color(0xFFCE526F)
                        )
                        CategoryCard(
                            "MeeTune",
                            Icons.Filled.MusicNote,
                            Color(0xFF318D88)
                        )
                    }

                    Spacer(Modifier.height(24.dp))

                    GlassPanel {
                        Text(
                            "Coming next",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(
                            "Search, content catalogues, media players and more.",
                            color = Muted,
                            fontSize = 13.sp
                        )
                    }

                    Spacer(Modifier.height(22.dp))
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .background(
                            Glass,
                            RoundedCornerShape(28.dp)
                        )
                        .border(
                            1.dp,
                            GlassLine,
                            RoundedCornerShape(28.dp)
                        )
                        .padding(vertical = 7.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    tabs.forEachIndexed { index, item ->
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { selected = index }
                                .padding(vertical = 5.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                item.icon,
                                contentDescription = item.label,
                                tint = if (selected == index) {
                                    Accent
                                } else {
                                    Muted
                                },
                                modifier = Modifier.size(21.dp)
                            )

                            Spacer(Modifier.height(3.dp))

                            Text(
                                item.label,
                                color = if (selected == index) {
                                    Color.White
                                } else {
                                    Muted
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
            modifier = Modifier.padding(18.dp),
            content = content
        )
    }
}

@Composable
private fun CategoryCard(
    name: String,
    icon: ImageVector,
    tint: Color
) {
    Column(
        modifier = Modifier
            .width(105.dp)
            .background(
                Glass,
                RoundedCornerShape(20.dp)
            )
            .border(
                1.dp,
                GlassLine,
                RoundedCornerShape(20.dp)
            )
            .padding(vertical = 17.dp, horizontal = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            icon,
            contentDescription = name,
            tint = tint,
            modifier = Modifier.size(29.dp)
        )

        Spacer(Modifier.height(10.dp))

        Text(
            name,
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}
