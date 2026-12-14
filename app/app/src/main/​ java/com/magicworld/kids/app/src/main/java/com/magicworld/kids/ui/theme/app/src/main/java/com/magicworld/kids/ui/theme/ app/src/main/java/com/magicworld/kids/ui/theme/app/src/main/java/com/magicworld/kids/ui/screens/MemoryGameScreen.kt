package com.magicworld.kids.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.magicworld.kids.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private data class MemoryCard(
    val id: Int,
    val emoji: String,
    val pairId: Int
)

@Composable
fun MemoryGameScreen(
    onBack: () -> Unit,
    onStarEarned: () -> Unit
) {
    val emojis = listOf(
        "🌸", "🦋", "🍓", "🌈",
        "🧁", "💜", "🐱", "⭐"
    )

    var cards by remember {
        mutableStateOf(createMemoryCards(emojis))
    }

    var selectedCards by remember {
        mutableStateOf(listOf<Int>())
    }

    var matchedPairs by remember {
        mutableStateOf(setOf<Int>())
    }

    var moves by remember {
        mutableIntStateOf(0)
    }

    var isBusy by remember {
        mutableStateOf(false)
    }

    val scope = rememberCoroutineScope()

    val isFinished = matchedPairs.size == emojis.size

    fun restartGame() {
        cards = createMemoryCards(emojis)
        selectedCards = emptyList()
        matchedPairs = emptySet()
        moves = 0
        isBusy = false
    }

    fun selectCard(card: MemoryCard) {
        if (isBusy || isFinished) return
        if (card.id in selectedCards) return
        if (card.pairId in matchedPairs) return
        if (selectedCards.size >= 2) return

        val updated = selectedCards + card.id
        selectedCards = updated

        if (updated.size == 2) {
            moves++

            val first = cards.first { it.id == updated[0] }
            val second = cards.first { it.id == updated[1] }

            if (first.pairId == second.pairId) {
                matchedPairs = matchedPairs + first.pairId
                selectedCards = emptyList()
                onStarEarned()
            } else {
                isBusy = true

                scope.launch {
                    delay(850)
                    selectedCards = emptyList()
                    isBusy = false
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftBackground)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("⬅ بازگشت", color = DeepPurple)
            }

            Text(
                text = "بازی حافظه 🧠",
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                color = DeepPurple
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = "⭐ جفت‌ها: ${matchedPairs.size}/8",
                fontSize = 15.sp,
                color = MainText
            )

            Text(
                text = "🎯 حرکت‌ها: $moves",
                fontSize = 15.sp,
                color = MainText
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        if (isFinished) {
            Text(
                text = "آفرین قهرمان! 🎉",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = AccentPink
            )

            Text(
                text = "همه جفت‌ها رو پیدا کردی! 💖",
                color = MainText
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = { restartGame() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = AccentPink
                )
            ) {
                Text("بازی دوباره 🔄")
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(9.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            items(cards, key = { it.id }) { card ->

                val isOpen =
                    card.id in selectedCards ||
                    card.pairId in matchedPairs

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(0.82f)
                        .clickable {
                            selectCard(card)
                        },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isOpen) {
                            SoftPink
                        } else {
                            PastelPurple
                        }
                    )
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (isOpen) card.emoji else "❔",
                            fontSize = 29.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        Button(
            onClick = { restartGame() },
            colors = ButtonDefaults.buttonColors(
                containerColor = DeepPurple
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("شروع دوباره 🔄")
        }
    }
}

private fun createMemoryCards(
    emojis: List<String>
): List<MemoryCard> {
    return emojis.flatMapIndexed { index, emoji ->
        listOf(
            MemoryCard(
                id = index * 2,
                emoji = emoji,
                pairId = index
            ),
            MemoryCard(
                id = index * 2 + 1,
                emoji = emoji,
                pairId = index
            )
        )
    }.shuffled()
}
