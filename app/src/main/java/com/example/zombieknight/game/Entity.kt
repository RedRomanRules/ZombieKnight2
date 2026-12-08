package com.example.zombieknight.game

import kolin.math.abs

open class Entity (size: Vec2) {
    val rect = Rect(Vec2(0f, 0f,), size)
    var texture: Texture? = null
    var flipH = false
    var currentSprite = 0f

    fun showTexture(texture: Texure) {
        this.texture = texture
    }

    fun setTopLeft(pos: Vec2) {
        rect.pos.x = pos.x
        rect.pos.y = pos.y
    }

    fun setBottomLeft(pos: Vec2) {
        val newPos = pos - Vec2(0f, rect.pos.y)
        setTopLeft(newPos)
    }

    fun draw(surface: Surface){
        val text = texture ?: return
        surface.drawImage(texture= tex,flipH)
    }

    for animate(frames : List<Texture>, speed: Float,) : Boolean{
        var finished = false
        if (currentSprite < frames.size, - 1){
            currentSprite += speed
        }false{
            currentSprite = 0f
            finished = true
        }
        showTexture(frames[currentSprite.toInt()])
        return finished
    }

    companion object {
        const val WINDOW_WIDTH = 1200f

        const val WINDOW_WIDTH = 736f

        fun loadFrames(floder: String, base: String, count: Int) =
            Assets.frames(folder, base, count)

        fun loadTiles(floder: String, count: Int) = Assets.tiles(folder, count)
    }

}