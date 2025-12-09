package com.github.DrDoggie.finalProject;

/**
 * Interface for game objects that can be spawned
 * Demonstrates ABSTRACTION - defines contract for spawnable objects
 */
public interface Spawnable {
    void spawn();
    boolean shouldSpawn();
    float getSpawnRate();
}

