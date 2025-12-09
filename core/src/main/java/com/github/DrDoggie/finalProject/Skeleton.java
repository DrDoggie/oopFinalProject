package com.github.DrDoggie.finalProject;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

/**
 * Skeleton enemy class - a tougher enemy type
 * Demonstrates INHERITANCE - extends Enemy (which extends Entity)
 * Demonstrates POLYMORPHISM - different behavior from Goblin despite same base class
 */
public class Skeleton extends Enemy {

    // Animation variables
    private Animation<TextureRegion> idleAnimation;
    private Animation<TextureRegion> walkAnimation;
    private Animation<TextureRegion> attackAnimation;
    private Animation<TextureRegion> deathAnimation;
    private Animation<TextureRegion> takeHitAnimation;
    private float stateTime;
    private boolean facingRight;

    // Animation state tracking
    private boolean isMoving;
    private boolean isTakingHit;
    private float takeHitTimer;
    private static final float TAKE_HIT_DURATION = 0.3f; // Duration to show hit animation

    private static final int SPRITE_WIDTH = 150;
    private static final int SPRITE_HEIGHT = 150;

    public Skeleton(float x, float y) {
        super(x, y, 120, 110, 100, 60, 20, 1.5f); // width, height, health, speed, damage, cooldown (BIGGER!)
        this.stateTime = 0f;
        this.facingRight = true;
        this.isMoving = false;
        this.isTakingHit = false;
        this.takeHitTimer = 0f;
        loadAnimations();
    }

    private void loadAnimations() {
        // Load sprite sheets for skeleton
        Texture idleSheet = new Texture(Gdx.files.internal("Skeleton/Idle.png"));
        Texture walkSheet = new Texture(Gdx.files.internal("Skeleton/Walk.png"));
        Texture attackSheet = new Texture(Gdx.files.internal("Skeleton/Attack.png"));
        Texture deathSheet = new Texture(Gdx.files.internal("Skeleton/Death.png"));
        Texture takeHitSheet = new Texture(Gdx.files.internal("Skeleton/Take Hit.png"));

        // Create idle animation
        TextureRegion[][] idleFrames = TextureRegion.split(idleSheet, SPRITE_WIDTH, SPRITE_HEIGHT);
        TextureRegion[] idleRegions = flattenFrames(idleFrames);
        if (idleRegions.length > 0) {
            idleAnimation = new Animation<>(0.1f, idleRegions);
        } else {
            idleAnimation = new Animation<>(0.1f, new TextureRegion(idleSheet));
        }

        // Create walk animation
        TextureRegion[][] walkFrames = TextureRegion.split(walkSheet, SPRITE_WIDTH, SPRITE_HEIGHT);
        TextureRegion[] walkRegions = flattenFrames(walkFrames);
        if (walkRegions.length > 0) {
            walkAnimation = new Animation<>(0.1f, walkRegions);
        } else {
            walkAnimation = new Animation<>(0.1f, new TextureRegion(walkSheet));
        }

        // Create attack animation
        TextureRegion[][] attackFrames = TextureRegion.split(attackSheet, SPRITE_WIDTH, SPRITE_HEIGHT);
        TextureRegion[] attackRegions = flattenFrames(attackFrames);
        if (attackRegions.length > 0) {
            attackAnimation = new Animation<>(0.08f, attackRegions);
        } else {
            attackAnimation = new Animation<>(0.08f, new TextureRegion(attackSheet));
        }

        // Create death animation
        TextureRegion[][] deathFrames = TextureRegion.split(deathSheet, SPRITE_WIDTH, SPRITE_HEIGHT);
        TextureRegion[] deathRegions = flattenFrames(deathFrames);
        if (deathRegions.length > 0) {
            deathAnimation = new Animation<>(0.15f, deathRegions);
        } else {
            deathAnimation = new Animation<>(0.15f, new TextureRegion(deathSheet));
        }

        // Create take hit animation
        TextureRegion[][] takeHitFrames = TextureRegion.split(takeHitSheet, SPRITE_WIDTH, SPRITE_HEIGHT);
        TextureRegion[] takeHitRegions = flattenFrames(takeHitFrames);
        if (takeHitRegions.length > 0) {
            takeHitAnimation = new Animation<>(0.08f, takeHitRegions);
        } else {
            takeHitAnimation = new Animation<>(0.08f, new TextureRegion(takeHitSheet));
        }
    }

    private TextureRegion[] flattenFrames(TextureRegion[][] frames) {
        if (frames == null || frames.length == 0 || frames[0].length == 0) {
            return new TextureRegion[0];
        }
        int rows = frames.length;
        int cols = frames[0].length;
        TextureRegion[] flattened = new TextureRegion[rows * cols];
        int index = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                flattened[index++] = frames[i][j];
            }
        }
        return flattened;
    }

    @Override
    public void update(float delta) {
        stateTime += delta;

        // Update take hit timer
        if (takeHitTimer > 0) {
            takeHitTimer -= delta;
            if (takeHitTimer <= 0) {
                isTakingHit = false;
            }
        }

        if (!isAlive()) return;

        // Track previous position to detect movement
        float prevX = getX();
        float prevY = getY();

        // Skeleton behavior: chase and attack player
        moveTowardsTarget(delta);
        attackTarget(delta);

        // Check if skeleton is actually moving
        isMoving = (Math.abs(getX() - prevX) > 0.1f || Math.abs(getY() - prevY) > 0.1f);

        // Update facing direction based on target position
        if (target != null) {
            facingRight = target.getX() > getX();
        }
    }

    @Override
    public void render(ShapeRenderer renderer) {
        // Keep this for health bar rendering
        if (!isAlive()) return;
        drawHealthBar(renderer);
    }

    // New method to render sprite
    public void renderSprite(SpriteBatch batch) {
        TextureRegion currentFrame;

        // Choose animation based on state (priority order: death > hit > walk > idle)
        if (!isAlive()) {
            currentFrame = deathAnimation.getKeyFrame(stateTime, false);
        } else if (isTakingHit) {
            currentFrame = takeHitAnimation.getKeyFrame(stateTime, false);
        } else if (isMoving) {
            // Skeleton is moving/chasing
            currentFrame = walkAnimation.getKeyFrame(stateTime, true);
        } else {
            // Skeleton is idle/standing still
            currentFrame = idleAnimation.getKeyFrame(stateTime, true);
        }

        // Flip sprite based on direction
        if (!facingRight && !currentFrame.isFlipX()) {
            currentFrame.flip(true, false);
        } else if (facingRight && currentFrame.isFlipX()) {
            currentFrame.flip(true, false);
        }

        // Draw the sprite
        batch.draw(currentFrame, getX(), getY(), getWidth(), getHeight());
    }

    @Override
    public Color getColor() {
        return new Color(0.8f, 0.8f, 0.8f, 1); // Light gray/white for skeletons
    }

    // POLYMORPHISM - Skeletons are tougher and take less damage
    @Override
    public void takeDamage(int damage) {
        super.takeDamage((int)(damage * 0.8f)); // Skeletons take 20% less damage

        // Trigger take hit animation
        if (isAlive()) {
            isTakingHit = true;
            takeHitTimer = TAKE_HIT_DURATION;
            stateTime = 0; // Reset animation time for hit animation
        }
    }
}

