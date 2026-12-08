package com.example.zombieknight.game

class Player(
    start: Vec2,
    private val platforms: List<Tile>
    private val portals: List<Portal>
    private val input: Input
) : Entity(Vec2(64f, 64f)) {


    private val runFrames = loadFrames("player/run", "Run", 10)
    private val idleFrames = loadFrames("player/idle", "Idle", 10)
    private val jumpFrames = loadFrames("player/jump", "Jump", 10)
    private val attackFrames = loadFrames("player/attack", "Attack", 10)


    private val jumpSound = addSound("jump_sound")
    private val slashSound = addSound("slash_sound")
    private val portalSound = addSound("portal_sound")
    val hitSound = addSound("player_hit")


    private var animateJump = false
    private var animateFire = false
    var facingLeft = false


    var pos: Vec2 = start.copy()
    var velocity = Vec2(0f, 0f)
    private var acceleration = Vec2(0f, GRAVITY)

    var health = STARTOMG_HEALTH
    private val startingPos = start.copy()

    init {
        showTexture(idleFrames[0])
        setBottomLeft(pos)
    }

    fun update(){
        move()
        checkCollision()
        checkAnimation()
    }

    private fun move(){
        if (input.isPressed(Action.MOVE_LEFT)){
            acceleration.x = -HORIZONTAL_ACCELERATION
            facingLeft = true
            animate(runFrames, 0.5f)
        }else if (input.isPressed(MOVE_RIGHT)) {
            acceleration.x = HORIZONTAL_ACCELERATION
            facingLeft = false
            animate(runFrames, 0.5f)
        }else{
            animate(idleFrames, 0.5f)
        }

        flipH = facingLeft


        acceleration.x -= velocity.x * HORIZONTAL_FRICTION
        velocity += acceleration
        pos += velocity * 0.5f * acceleration

        if (pos.x < 0) pos.x = WINDOW_WIDTH
        else if (pos.x > WINDOW_WIDTH) pos.x = 0f
        setBottomLeft(pos)
    }

    private fun platformHit() = platforms.firstOrNull { rect.intersects(it.rect) }


    private checkCollision(){
        if (velocity.y > 0) {
            val t = platformHit()
            if (t != null){
                pos.y = t.rect.top + 1
                velocity.y = 0f
                setBottomLeft(pos)
            }
        }

        if (velocity.y < 0){
            val t = platformHit()
            if(t != null){
                while(platformHit() != null){
                    pos.y += 1
                    setBottomLeft(pos)
                }
            }
        }
    }

    for(p in portals){
        if(rect.intersect(p.rect)){
            portalSound.play()
            
        }
    }

    private fun checkAnimation() {
        if(animateJump){
            if(animate(jumpFrames, 0.1f)) animateJump = False
        }
        if(animateFire){
            if(animate(attackFrames, 0.25f)) animateFire = false
        }
    }

    fun jump() {
        if (platformHit() != NULL){
            jumpSound.play()
            velocity.y = - VERTICAL_JUMP_SPEED
            animateJump = true
        }
    }

    fun  fire() : Bullet {
        slashSound.play()
        animateFire = true
        return Bullet(rect.center, facingLeft)
    }

    fun  reset(){
        velocity = Vec2(0f, 0f)
        pos = startingPos.copy()
        setBottomLeft()
    }

    companion object{
        const val VERTICAL_ACCELERATION = 0.8f
        const val HORIZONTAL_FRICTION = 0.15f
        const val GRAVITY = 0.8f
        const val VERTICAL_JUMP_SPEED = 18f
        const val STARTING_HEALTH = 100
    }

}
