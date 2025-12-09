package com.github.DrDoggie.finalProject;

import com.badlogic.gdx.Gdx;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Manages enemy spawning in the game
 * Demonstrates ABSTRACTION - implements Spawnable interface
 * Demonstrates POLYMORPHISM - manages different enemy types through Enemy base class
 */
public class EnemySpawner implements Spawnable {
    private List<Enemy> enemies;
    private Player player;
    private float spawnTimer;
    private float spawnRate;
    private Random random;
    private int waveNumber;
    private int enemiesSpawnedThisWave;
    private int enemiesPerWave;
    private float waveTimer;
    private float waveDuration;

    public EnemySpawner(Player player) {
        this.enemies = new ArrayList<>();
        this.player = player;
        this.spawnRate = 2.0f; // Spawn every 2 seconds
        this.spawnTimer = spawnRate;
        this.random = new Random();
        this.waveNumber = 1;
        this.enemiesSpawnedThisWave = 0;
        this.enemiesPerWave = 5;
        this.waveTimer = 0;
        this.waveDuration = 30.0f; // 30 seconds per wave
    }

    @Override
    public void spawn() {
        // No limit - spawn continuously based on timer
        // Wave system now based on time, not completion

        // Random spawn position at screen edges
        float x, y;
        int edge = random.nextInt(4);
        switch (edge) {
            case 0: // Top
                x = random.nextFloat() * Gdx.graphics.getWidth();
                y = Gdx.graphics.getHeight();
                break;
            case 1: // Bottom
                x = random.nextFloat() * Gdx.graphics.getWidth();
                y = 0;
                break;
            case 2: // Left
                x = 0;
                y = random.nextFloat() * Gdx.graphics.getHeight();
                break;
            default: // Right
                x = Gdx.graphics.getWidth();
                y = random.nextFloat() * Gdx.graphics.getHeight();
                break;
        }

        // POLYMORPHISM - create different enemy types randomly
        Enemy enemy;
        // 50/50 chance for Goblin or Skeleton from the start!
        if (random.nextFloat() < 0.5f) {
            enemy = new Skeleton(x, y);
        } else {
            enemy = new Goblin(x, y);
        }

        enemy.setTarget(player);
        enemies.add(enemy);
        enemiesSpawnedThisWave++;
    }


    @Override
    public boolean shouldSpawn() {
        return true; // Always spawn - unlimited!
    }

    @Override
    public float getSpawnRate() {
        return spawnRate;
    }

    public void update(float delta) {
        // Update wave timer
        waveTimer += delta;
        if (waveTimer >= waveDuration) {
            startNewWave();
            waveTimer = 0;
        }

        // Spawn enemies
        spawnTimer -= delta;
        if (spawnTimer <= 0 && shouldSpawn()) {
            spawn();
            spawnTimer = spawnRate;
        }

        // Update all enemies (POLYMORPHISM - each enemy type updates differently)
        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) {
                enemy.update(delta);
            }
        }
    }

    private void startNewWave() {
        waveNumber++;
        enemiesSpawnedThisWave = 0;
        spawnRate = Math.max(0.5f, spawnRate - 0.1f); // Faster spawning (min 0.5s)
        waveDuration = Math.max(20.0f, waveDuration - 2.0f); // Waves get shorter (min 20s)
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public int getWaveNumber() {
        return waveNumber;
    }

    public int getAliveEnemyCount() {
        int count = 0;
        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) count++;
        }
        return count;
    }

    public float getTimeUntilNextWave() {
        return waveDuration - waveTimer;
    }

    public int getEnemiesSpawnedThisWave() {
        return enemiesSpawnedThisWave;
    }
}

