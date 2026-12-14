package com.magicworld.kids.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.magicworld.kids.ui.theme.*

private data class GameItem(
    val title: String,
    val emoji: String,
    val enabled: Boolean
)

@Composable
fun HomeScreen(
    stars: Int,
    onPlayMemory: () -> Unit
) {
    val games = listOf(
        GameItem("نقاشی و رنگ‌آمیزی", "🎨", false),
        GameItem("لباس‌های فانتزی", "👗", false),
        GameItem("پازل جادویی", "🧩", false),
        GameItem("بازی حافظه", "🧠", true),
        GameItem("نقطه‌بازی", "✨", false),
        GameItem("اتاق جادویی", "🏰", false),
        GameItem("بازی هوش", "🌟", false)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftBackground)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "🌸 دنیای جادویی کوچولوها 🌸",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = DeepPurple,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "اینجا دنیای شادی و بازیه!",
            fontSize = 16.sp,
            color = MainText
        )

        Spacer(modifier = Modifier.height(18.dp))

        Surface(
            shape = RoundedCornerShape(24.dp),
            color = StarYellow
        ) {
            Text(
                text = "⭐ ستاره‌های من: $stars",
                modifier = Modifier.padding(
                    horizontal = 24.dp,
                    vertical = 12.dp
                ),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MainText
            )
        }

        Spacer(modifier = Modifier.height(22.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(games) { game ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(145.dp)
                        .clickable(
                            enabled = game.enabled
                        ) {
                            if (game.enabled) {
                                onPlayMemory()
                            }
                        },
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (game.enabled) {
                            SoftPink
                        } else {
                            PastelPurple.copy(alpha = 0.35f)
                        }
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 3.dp
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = game.emoji,
                            fontSize = 38.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = game.title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = DeepPurple,
                            textAlign = TextAlign.Center
                        )

                        if (!game.enabled) {
                            Text(
                                text = "به‌زودی ✨",
                                fontSize = 11.sp,
                                color = MainText
                            )
                        } else {
                            Text(
                                text = "شروع بازی 💖",
                                fontSize = 12.sp,
                                color = MainText
                            )
                        }
                    }
                }
            }
        }
    }
}
