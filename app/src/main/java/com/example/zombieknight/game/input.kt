package com.example.zombieknight.game

enum class Action {
    MOVE_LEFT,
    MOVE_RIGHT,
    JUMP,
    FIRE,
    ACCEPT
}

class input {

    private val held = mutableSetOf<Action>()
    private val pressed = mutavbeSetOf<Action>()

    fun isPressed(action: Action) = action in held

    fun justPressed(action: Action) = action in pressed

    fun pressAction(action: Action) {
        if(action !in held) pressed.add(action)
        held.add(action)
    }

    fun releaseAction(action: Action) = held.remove(element = action)

    fun releaseAll() = held.clear()

    fun endTick() = pressed.clear()


}