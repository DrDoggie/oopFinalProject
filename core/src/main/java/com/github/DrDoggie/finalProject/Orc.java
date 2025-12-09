package com.github.DrDoggie.finalProject;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

/**
 * Orc enemy class - a tougher enemy type
 * Demonstrates INHERITANCE - extends Enemy (which extends Entity)
 * Demonstrates POLYMORPHISM - different behavior from Goblin despite same base class
 */
public class Orc extends Enemy {

    // Animation variables
    private Animation<TextureRegion> idleAnimation;
    private Animation<TextureRegion> runAnimation;
    private Animation<TextureRegion> attackAnimation;
    private Animation<TextureRegion> deathAnimation;
    private float stateTime;
    private boolean facingRight;

    private static final int SPRITE_WIDTH = 128;
    private static final int SPRITE_HEIGHT = 128;

    public Orc(float x, float y) {
        super(x, y, 120, 110, 100, 60, 20, 1.5f); // width, height, health, speed, damage, cooldown (BIGGER!)
        this.stateTime = 0f;
        this.facingRight = true;
        loadAnimations();
    }

    private void loadAnimations() {
        // Load sprite sheets for orc from the new Orc01 folder
        Texture idleSheet = new Texture(Gdx.files.internal("Orc/Orc01/SideScroller/Orc01_01_S_Idle.png"));
        Texture runSheet = new Texture(Gdx.files.internal("Orc/Orc01/SideScroller/Orc01_01_S_Run.png"));
        Texture attackSheet = new Texture(Gdx.files.internal("Orc/Orc01/SideScroller/Orc01_01_S_Attack01.png"));
        Texture deathSheet = new Texture(Gdx.files.internal("Orc/Orc01/SideScroller/Orc01_01_S_Die.png"));

        // Calculate frame dimensions based on texture size
        // Most sprite sheets are laid out horizontally
        int idleCols = idleSheet.getWidth() / SPRITE_WIDTH;
        int runCols = runSheet.getWidth() / SPRITE_WIDTH;
        int attackCols = attackSheet.getWidth() / SPRITE_WIDTH;
        int deathCols = deathSheet.getWidth() / SPRITE_WIDTH;

        // Create idle animation
        TextureRegion[][] idleFrames = TextureRegion.split(idleSheet, SPRITE_WIDTH, SPRITE_HEIGHT);
        TextureRegion[] idleRegions = flattenFrames(idleFrames);
        if (idleRegions.length > 0) {
            idleAnimation = new Animation<>(0.1f, idleRegions);
        } else {
            // Fallback: use whole texture as single frame
            idleAnimation = new Animation<>(0.1f, new TextureRegion(idleSheet));
        }

        // Create run animation
        TextureRegion[][] runFrames = TextureRegion.split(runSheet, SPRITE_WIDTH, SPRITE_HEIGHT);
        TextureRegion[] runRegions = flattenFrames(runFrames);
        if (runRegions.length > 0) {
            runAnimation = new Animation<>(0.1f, runRegions);
        } else {
            runAnimation = new Animation<>(0.1f, new TextureRegion(runSheet));
        }

        // Create attack animation
        TextureRegion[][] attackFrames = TextureRegion.split(attackSheet, SPRITE_WIDTH, SPRITE_HEIGHT);
        TextureRegion[] attackRegions = flattenFrames(attackFrames);
        if (attackRegions.length > 0) {
            attackAnimation = new Animation<>(0.1f, attackRegions);
        } else {
            attackAnimation = new Animation<>(0.1f, new TextureRegion(attackSheet));
        }

        // Create death animation
        TextureRegion[][] deathFrames = TextureRegion.split(deathSheet, SPRITE_WIDTH, SPRITE_HEIGHT);
        TextureRegion[] deathRegions = flattenFrames(deathFrames);
        if (deathRegions.length > 0) {
            deathAnimation = new Animation<>(0.15f, deathRegions);
        } else {
            deathAnimation = new Animation<>(0.15f, new TextureRegion(deathSheet));
        }
    }

    private TextureRegion[] flattenFrames(TextureRegion[][] frames) {
        if (frames == null || frames.length == 0 || frames[0].length == 0) {
            // Return a single frame if split failed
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
        if (!isAlive()) return;

        // Orc behavior: chase and attack player (same as goblin but with different stats)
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
            // Orcs are always running (chasing player)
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
        return new Color(0.6f, 0.2f, 0.2f, 1); // Dark red/brown for orcs
    }

    // POLYMORPHISM - Orcs are tougher and take less damage
    @Override
    public void takeDamage(int damage) {
        super.takeDamage((int)(damage * 0.8f)); // Orcs take 20% less damage
    }
}

