package com.github.DrDoggie.finalProject;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

/**
 * Player class representing the Knight
 * Demonstrates INHERITANCE - extends Entity
 * Demonstrates POLYMORPHISM - overrides abstract methods with specific implementation
 */
public class Player extends Entity {
    private int attackDamage;
    private float attackCooldown;
    private float attackTimer;

    // Animation variables
    private Animation<TextureRegion> idleAnimation;
    private Animation<TextureRegion> runAnimation;
    private Animation<TextureRegion> attackAnimation;
    private Animation<TextureRegion> deathAnimation;
    private float stateTime;
    private boolean isMoving;
    private boolean isAttacking;
    private boolean facingRight;

    private static final int FRAME_COLS = 10;
    private static final int SPRITE_WIDTH = 120;
    private static final int SPRITE_HEIGHT = 80;

    public Player(float x, float y) {
        super(x, y, 120, 100, 100, 200); // width, height, maxHealth, speed (BIGGER!)
        this.attackDamage = 25;
        this.attackCooldown = 0.5f; // Half second between attacks
        this.attackTimer = 0;
        this.stateTime = 0f;
        this.isMoving = false;
        this.isAttacking = false;
        this.facingRight = true;

        loadAnimations();
    }

    private void loadAnimations() {
        // Load sprite sheets
        Texture idleSheet = new Texture(Gdx.files.internal("Player/Colour1/NoOutline/120x80_PNGSheets/_Idle.png"));
        Texture runSheet = new Texture(Gdx.files.internal("Player/Colour1/NoOutline/120x80_PNGSheets/_Run.png"));
        Texture attackSheet = new Texture(Gdx.files.internal("Player/Colour1/NoOutline/120x80_PNGSheets/_Attack.png"));
        Texture deathSheet = new Texture(Gdx.files.internal("Player/Colour1/NoOutline/120x80_PNGSheets/_Death.png"));

        // Create idle animation - split and flatten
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
        attackAnimation = new Animation<>(0.05f, attackRegions);

        // Create death animation
        TextureRegion[][] deathFrames = TextureRegion.split(deathSheet, SPRITE_WIDTH, SPRITE_HEIGHT);
        TextureRegion[] deathRegions = flattenFrames(deathFrames);
        deathAnimation = new Animation<>(0.1f, deathRegions);
    }

    // Helper method to flatten 2D texture array into 1D array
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
        if (!isAlive()) {
            stateTime += delta;
            return;
        }

        // Update timers
        stateTime += delta;
        if (attackTimer > 0) {
            attackTimer -= delta;
            if (attackTimer <= 0) {
                isAttacking = false;
            }
        }

        // Movement controls
        float newX = getX();
        float newY = getY();
        isMoving = false;

        if (Gdx.input.isKeyPressed(Input.Keys.W) || Gdx.input.isKeyPressed(Input.Keys.UP)) {
            newY += getSpeed() * delta;
            isMoving = true;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S) || Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            newY -= getSpeed() * delta;
            isMoving = true;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.A) || Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            newX -= getSpeed() * delta;
            isMoving = true;
            facingRight = false;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.D) || Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            newX += getSpeed() * delta;
            isMoving = true;
            facingRight = true;
        }

        // Keep player within screen bounds
        newX = Math.max(0, Math.min(Gdx.graphics.getWidth() - getWidth(), newX));
        newY = Math.max(0, Math.min(Gdx.graphics.getHeight() - getHeight(), newY));

        setX(newX);
        setY(newY);
    }

    @Override
    public void render(ShapeRenderer renderer) {
        // Keep this for compatibility, but actual rendering done in renderSprite
        if (!isAlive()) return;

        // Draw health bar with shapes
        drawHealthBar(renderer);
    }

    // New method to render the sprite
    public void renderSprite(SpriteBatch batch) {
        TextureRegion currentFrame;

        // Choose animation based on state
        if (!isAlive()) {
            currentFrame = deathAnimation.getKeyFrame(stateTime, false);
        } else if (isAttacking) {
            currentFrame = attackAnimation.getKeyFrame(stateTime, false);
        } else if (isMoving) {
            currentFrame = runAnimation.getKeyFrame(stateTime, true);
        } else {
            currentFrame = idleAnimation.getKeyFrame(stateTime, true);
        }

        // Flip sprite if facing left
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
        return Color.BLUE; // Knight in blue armor
    }

    // POLYMORPHISM - Player-specific method
    public boolean canAttack() {
        return attackTimer <= 0;
    }

    public void attack(Enemy enemy) {
        if (canAttack() && isAlive()) {
            enemy.takeDamage(attackDamage);
            attackTimer = attackCooldown;
            isAttacking = true;
            stateTime = 0; // Reset animation
        }
    }

    // Trigger attack animation without enemy (just the animation)
    public void performAttack() {
        if (canAttack() && isAlive()) {
            attackTimer = attackCooldown;
            isAttacking = true;
            stateTime = 0; // Reset animation
        }
    }

    private void drawHealthBar(ShapeRenderer renderer) {
        float barWidth = getWidth();
        float barHeight = 5;
        float barY = getY() + getHeight() + 8;

        // Background (red)
        renderer.setColor(Color.RED);
        renderer.rect(getX(), barY, barWidth, barHeight);

        // Health (green)
        float healthPercent = (float) getHealth() / getMaxHealth();
        renderer.setColor(Color.GREEN);
        renderer.rect(getX(), barY, barWidth * healthPercent, barHeight);
    }

    public void dispose() {
        // Dispose textures if needed
    }

    public int getAttackDamage() {
        return attackDamage;
    }
}

