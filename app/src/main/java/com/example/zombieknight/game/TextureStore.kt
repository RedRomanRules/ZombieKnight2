package com.example.zombieknight.game

interface TextureStore {
    fun get(path: Texture) : ImageBitmap?

    fun preload()
}