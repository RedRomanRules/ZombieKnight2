package com.example.zombieknight.game

import android.os.Message

class Game (private val world: World, private val player: Player) {

    var score = 0

    var roundNumebr = 1

    var frameCOunt = 0

    var roundTime = STARTING_ROUND_TIME

    var zombieCreationTime = STARTING_ZOMBIE_CREATION_TIME

    var paused = false
        private set

    var mainText = ""
        private set

    var subText = ""
        private set

    private var onResume: (() -> Unit)? = null

    companion object {
        const val STARTING_ROUND_TIME = 30
        const val STARTING_ZOMBIE_CREATION_TIME = 5
    }


    private fun checkGameOver() {
        if (player.health <= 0) {
            music.stop()
            pauseGame(
                "Game Over! Final Score: $score",
                "Tap or press Enter to play again...",
            ) {resetGame() }
    }
}

    private fun startNewRound() {
        roundNumebr += 1
        if (roundNumebr < STARTING_ZOMBIE_CREATION_TIME) zombieCreationTime -= 1
        roundTime = STARTING_ROUND_TIME
        world.clearAll()
        player.reset()
        pauseGame(
            mainMessage = "You survived the night!",
            subMessage = "Tap or press Enter to continue...",
            then = null
        )
    }

    fun pauseGame(mainMessage: String, subMessage: String, then: (() -> Unit?) {
        music.pause()
        mainText = mainMessage
        subText = subMessage
        paused = true
        onResume = then
    }

    fun  resume() {
        paused = false
        if (music.playing) music.resume() else music.play()
        onResume?.invoke()
    }

    private fun resetGame() {
        score = 0
        roundNumebr = 1
        roundTime = STARTING_ROUND_TIME
        zombieCreationTime = STARTING_ZOMBIE_CREATION_TIME
        player.health = Player.STARTING_HEALTH
        player.reset()
        world.clearAll()
        music.play()
    }



    companion object {
        const val STARTING_ROUND_TIME = 30
        const val  STARTING_ZOMBIE_CREATION_TIME = 5
    }

}