package com.magicworld.kids

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import com.magicworld.kids.ui.screens.HomeScreen
import com.magicworld.kids.ui.screens.MemoryGameScreen
import com.magicworld.kids.ui.theme.MagicWorldTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MagicWorldTheme {

                var showMemoryGame by rememberSaveable {
                    mutableStateOf(false)
                }

                var stars by rememberSaveable {
                    mutableIntStateOf(0)
                }

                if (showMemoryGame) {

                    MemoryGameScreen(
                        onBack = {
                            showMemoryGame = false
                        },
                        onStarEarned = {
                            stars++
                        }
                    )

                } else {

                    HomeScreen(
                        stars = stars,
                        onPlayMemory = {
                            showMemoryGame = true
                        }
                    )
                }
            }
        }
    }
}
