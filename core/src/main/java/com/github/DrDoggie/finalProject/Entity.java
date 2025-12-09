package com.github.DrDoggie.finalProject;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

/**
 * Abstract base class for all game entities
 * Demonstrates ABSTRACTION - provides common structure for all entities
 * Demonstrates ENCAPSULATION - uses private fields with getters/setters
 */
public abstract class Entity {
    // Private fields (ENCAPSULATION)
    private float x;
    private float y;
    private float width;
    private float height;
    private int health;
    private int maxHealth;
    private float speed;
    private boolean alive;

    public Entity(float x, float y, float width, float height, int maxHealth, float speed) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.speed = speed;
        this.alive = true;
    }

    // Abstract methods (ABSTRACTION) - must be implemented by subclasses
    public abstract void update(float delta);
    public abstract void render(ShapeRenderer renderer);
    public abstract Color getColor();

    // Common method that can be overridden (POLYMORPHISM)
    public void takeDamage(int damage) {
        health -= damage;
        if (health <= 0) {
            health = 0;
            alive = false;
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public boolean collidesWith(Entity other) {
        return this.getBounds().overlaps(other.getBounds());
    }

    // Getters and Setters (ENCAPSULATION)
    public float getX() { return x; }
    public void setX(float x) { this.x = x; }

    public float getY() { return y; }
    public void setY(float y) { this.y = y; }

    public float getWidth() { return width; }
    public float getHeight() { return height; }

    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }

    public int getMaxHealth() { return maxHealth; }

    public float getSpeed() { return speed; }
    public void setSpeed(float speed) { this.speed = speed; }

    public boolean isAlive() { return alive; }
    public void setAlive(boolean alive) { this.alive = alive; }
}

