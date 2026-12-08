package com.example.zombieknight.game

import androidx.compose.animation.core.animate

object RubyMaker (pps: Vec2) :
     Entity(size = Vec2(x = 64f, y = 64f)){

    private val frames = laodTiles(folder = "ruby", count= 7)

    init {
        showTexture(frames[0])
        setBottomLeft(x=20 * 32f, y=0f)
    }

    fun update() {
        animate(frames, speed= 0.25f)
    }
}