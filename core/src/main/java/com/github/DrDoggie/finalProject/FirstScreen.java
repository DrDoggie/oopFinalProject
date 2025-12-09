package com.github.DrDoggie.finalProject;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * Main game screen - Medieval Fantasy Knight vs Goblins
 * Demonstrates all 4 OOP concepts through game entities
 */
public class FirstScreen implements Screen {
    private Player player;
    private EnemySpawner enemySpawner;
    private ShapeRenderer shapeRenderer;
    private SpriteBatch batch;
    private BitmapFont font;

    private boolean gameOver;
    private int score;

    @Override
    public void show() {
        // Initialize game objects
        player = new Player(Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f);
        enemySpawner = new EnemySpawner(player);
        shapeRenderer = new ShapeRenderer();
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.setColor(Color.WHITE);
        font.getData().setScale(2);

        gameOver = false;
        score = 0;
    }

    @Override
    public void render(float delta) {
        // Clear screen
        Gdx.gl.glClearColor(0.1f, 0.1f, 0.15f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if (!gameOver) {
            update(delta);
        } else {
            // Check for restart
            if (Gdx.input.isKeyJustPressed(Input.Keys.R)) {
                restart();
            }
        }

        renderGame();
        renderUI();
    }

    private void update(float delta) {
        // Update player
        player.update(delta);

        // Update enemies
        enemySpawner.update(delta);

        // Check for player attacks (SPACE key)
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            // Always trigger attack animation
            player.performAttack();

            // Deal damage to nearby enemies - demonstrates POLYMORPHISM
            for (Enemy enemy : enemySpawner.getEnemies()) {
                if (enemy.isAlive() && player.collidesWith(enemy)) {
                    enemy.takeDamage(player.getAttackDamage());
                    if (!enemy.isAlive()) {
                        score += (enemy instanceof Skeleton) ? 20 : 10; // Skeletons worth more points
                    }
                }
            }
        }

        // Check if player is dead
        if (!player.isAlive()) {
            gameOver = true;
        }
    }

    private void renderGame() {
        // Render sprites first
        batch.begin();

        // Render player sprite
        player.renderSprite(batch);

        // Render enemy sprites (demonstrates POLYMORPHISM - different enemy types)
        for (Enemy enemy : enemySpawner.getEnemies()) {
            if (enemy.isAlive() || enemy instanceof Goblin || enemy instanceof Skeleton) {
                // Use polymorphism - call renderSprite on different enemy types
                if (enemy instanceof Goblin) {
                    ((Goblin) enemy).renderSprite(batch);
                } else if (enemy instanceof Skeleton) {
                    ((Skeleton) enemy).renderSprite(batch);
                }
            }
        }

        batch.end();

        // Then render shapes (health bars)
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        // Render player health bar
        player.render(shapeRenderer);

        // Render enemy health bars
        for (Enemy enemy : enemySpawner.getEnemies()) {
            if (enemy.isAlive()) {
                enemy.render(shapeRenderer);
            }
        }

        shapeRenderer.end();
    }

    private void renderUI() {
        batch.begin();

        // Display game stats
        font.draw(batch, "Knight's Health: " + player.getHealth(), 10, Gdx.graphics.getHeight() - 10);
        font.draw(batch, "Score: " + score, 10, Gdx.graphics.getHeight() - 40);
        font.draw(batch, "Wave: " + enemySpawner.getWaveNumber(), 10, Gdx.graphics.getHeight() - 70);
        font.draw(batch, "Enemies Alive: " + enemySpawner.getAliveEnemyCount(), 10, Gdx.graphics.getHeight() - 100);

        // Show time until next wave
        int timeLeft = (int) enemySpawner.getTimeUntilNextWave();
        font.draw(batch, "Next Wave: " + timeLeft + "s", 10, Gdx.graphics.getHeight() - 130);

        // Instructions
        font.draw(batch, "WASD/Arrows: Move", 10, 80);
        font.draw(batch, "SPACE: Attack", 10, 50);

        if (gameOver) {
            font.getData().setScale(3);
            font.draw(batch, "GAME OVER!", Gdx.graphics.getWidth() / 2f - 100, Gdx.graphics.getHeight() / 2f + 50);
            font.draw(batch, "Final Score: " + score, Gdx.graphics.getWidth() / 2f - 120, Gdx.graphics.getHeight() / 2f);
            font.getData().setScale(2);
            font.draw(batch, "Press R to Restart", Gdx.graphics.getWidth() / 2f - 100, Gdx.graphics.getHeight() / 2f - 50);
        }

        batch.end();
    }

    private void restart() {
        player = new Player(Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f);
        enemySpawner = new EnemySpawner(player);
        gameOver = false;
        score = 0;
    }

    @Override
    public void resize(int width, int height) {
        if(width <= 0 || height <= 0) return;
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        shapeRenderer.dispose();
        batch.dispose();
        font.dispose();
        player.dispose();
    }
}
