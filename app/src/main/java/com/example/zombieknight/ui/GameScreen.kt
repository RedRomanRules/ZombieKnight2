package com.example.zombieknight.ui


import android.graphics.fonts.FontFamily
import android.renderscript.ScriptGroup
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.zombieknight.game.World
import com.example.zombieknight.Font

private const val TICK_HAND = 1_000_000_000L / 60
private val GREEN = Color(25, 200, 25);

class GameFonts(val pixel: FontFamily, val title: FontFamily)


@Composable
fun GameScreen(
    world: World,
    input: Input,
    texture: TextureStore,
    font: GameFonts){


    var hud by remember { mutableStateOf(world.game.hud()) }

}