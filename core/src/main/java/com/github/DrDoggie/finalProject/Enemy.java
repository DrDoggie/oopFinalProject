package com.github.DrDoggie.finalProject;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

/**
 * Enemy base class representing hostile entities
 * Demonstrates INHERITANCE - extends Entity
 * Demonstrates ABSTRACTION - provides base for different enemy types
 */
public abstract class Enemy extends Entity {
    protected int attackDamage;
    protected float attackCooldown;
    protected float attackTimer;
    protected Player target;

    public Enemy(float x, float y, float width, float height, int maxHealth, float speed, int attackDamage, float attackCooldown) {
        super(x, y, width, height, maxHealth, speed);
        this.attackDamage = attackDamage;
        this.attackCooldown = attackCooldown;
        this.attackTimer = 0;
    }

    public void setTarget(Player target) {
        this.target = target;
    }

    protected void moveTowardsTarget(float delta) {
        if (target == null || !isAlive() || !target.isAlive()) return;

        float dx = target.getX() - getX();
        float dy = target.getY() - getY();
        float distance = (float) Math.sqrt(dx * dx + dy * dy);

        if (distance > 0) {
            float moveX = (dx / distance) * getSpeed() * delta;
            float moveY = (dy / distance) * getSpeed() * delta;
            setX(getX() + moveX);
            setY(getY() + moveY);
        }
    }

    protected void attackTarget(float delta) {
        if (target == null || !isAlive() || !target.isAlive()) return;

        attackTimer -= delta;

        if (collidesWith(target) && attackTimer <= 0) {
            target.takeDamage(attackDamage);
            attackTimer = attackCooldown;
        }
    }

    protected void drawHealthBar(ShapeRenderer renderer) {
        float barWidth = getWidth();
        float barHeight = 4;
        float barY = getY() + getHeight() + 3;

        renderer.setColor(Color.RED);
        renderer.rect(getX(), barY, barWidth, barHeight);

        float healthPercent = (float) getHealth() / getMaxHealth();
        renderer.setColor(Color.GREEN);
        renderer.rect(getX(), barY, barWidth * healthPercent, barHeight);
    }

    public int getAttackDamage() {
        return attackDamage;
    }
}

