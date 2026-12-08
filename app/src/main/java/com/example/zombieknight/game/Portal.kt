package com.example.zombieknight.game

class Portal (
    pos: Vec2,
    color: String
) : Entity(size=Vec2(x=72f, y=72f)) {

    private val frames= loadTiles("portals/$color", count= 22)



    init{
        currentSprite = frames.indices.random().toFloat()
        showTexture(frames[currentSprite.toInt()])
        setBottomLeft(pos)
    }

    fun update(){
        animate(frames, speed= 0.2f)
    }

}