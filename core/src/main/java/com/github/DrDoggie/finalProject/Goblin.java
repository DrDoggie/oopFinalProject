package com.github.DrDoggie.finalProject;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

/**
 * Goblin enemy class
 * Demonstrates INHERITANCE - extends Enemy (which extends Entity)
 * Demonstrates POLYMORPHISM - provides specific implementation for goblin behavior
 */
public class Goblin extends Enemy {

    // Animation variables
    private Animation<TextureRegion> idleAnimation;
    private Animation<TextureRegion> runAnimation;
    private Animation<TextureRegion> attackAnimation;
    private Animation<TextureRegion> deathAnimation;
    private float stateTime;
    private boolean facingRight;

    private static final int SPRITE_WIDTH = 150;
    private static final int SPRITE_HEIGHT = 150;

    public Goblin(float x, float y) {
        super(x, y, 100, 90, 50, 80, 10, 1.0f); // width, height, health, speed, damage, cooldown (BIGGER!)
        this.stateTime = 0f;
        this.facingRight = true;
        loadAnimations();
    }

    private void loadAnimations() {
        // Load sprite sheets for goblin
        Texture idleSheet = new Texture(Gdx.files.internal("Goblin/AmberGoblin/Idle.png"));
        Texture runSheet = new Texture(Gdx.files.internal("Goblin/AmberGoblin/Run.png"));
        Texture attackSheet = new Texture(Gdx.files.internal("Goblin/AmberGoblin/Attack1.png"));
        Texture deathSheet = new Texture(Gdx.files.internal("Goblin/AmberGoblin/Death.png"));

        // Create idle animation
        TextureRegion[][] idleFrames = TextureRegion.split(idleSheet, SPRITE_WIDTH, SPRITE_HEIGHT);
        TextureRegion[] idleRegions = flattenFrames(idleFrames);
        idleAnimation = new Animation<>(0.1f, idleRegions);

        // Create run animation
        TextureRegion[][] runFrames = TextureRegion.split(runSheet, SPRITE_WIDTH, SPRITE_HEIGHT);
        TextureRegion[] runRegions = flattenFrames(runFrames);
        runAnimation = new Animation<>(0.08f, runRegions);

        // Create attack animation
        TextureRegion[][] attackFrames = TextureRegion.split(attackSheet, SPRITE_WIDTH, SPRITE_HEIGHT);
        TextureRegion[] attackRegions = flattenFrames(attackFrames);
        attackAnimation = new Animation<>(0.08f, attackRegions);

        // Create death animation
        TextureRegion[][] deathFrames = TextureRegion.split(deathSheet, SPRITE_WIDTH, SPRITE_HEIGHT);
        TextureRegion[] deathRegions = flattenFrames(deathFrames);
        deathAnimation = new Animation<>(0.1f, deathRegions);
    }

    private TextureRegion[] flattenFrames(TextureRegion[][] frames) {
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
        if (!isAlive()) return;

        // Goblin behavior: chase and attack player
        moveTowardsTarget(delta);
        attackTarget(delta);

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

        // Choose animation based on state
        if (!isAlive()) {
            currentFrame = deathAnimation.getKeyFrame(stateTime, false);
        } else {
            // Goblins are always running (chasing player)
            currentFrame = runAnimation.getKeyFrame(stateTime, true);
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
        return Color.GREEN; // Goblins are green
    }

    // POLYMORPHISM - Goblin takes more damage (they're weaker)
    @Override
    public void takeDamage(int damage) {
        super.takeDamage((int)(damage * 1.2f)); // Goblins take 20% more damage
    }
}

