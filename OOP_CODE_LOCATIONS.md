# OOP Concepts - Code Locations

This document shows you EXACTLY where each OOP concept is implemented in the code.

## 1. ENCAPSULATION 🔒

### File: `Entity.java`

**Private Fields (Lines 14-21):**
```java
private float x;
private float y;
private float width;
private float height;
private int health;
private int maxHealth;
private float speed;
private boolean alive;
```

**Public Getters/Setters (Lines 57-75):**
```java
public float getX() { return x; }
public void setX(float x) { this.x = x; }
public float getY() { return y; }
public void setY(float y) { this.y = y; }
// ... etc
```

**Why This is Encapsulation:**
- Data is PRIVATE (hidden from outside access)
- Access is controlled through PUBLIC methods
- Other classes can't directly modify the internal state

---

## 2. INHERITANCE 👨‍👦

### File: `Player.java` (Line 13)
```java
public class Player extends Entity {
```
**Inherits from Entity:** position, health, speed, all getters/setters

### File: `Enemy.java` (Line 11)
```java
public abstract class Enemy extends Entity {
```
**Inherits from Entity:** position, health, speed, all getters/setters

### File: `Goblin.java` (Line 11)
```java
public class Goblin extends Enemy {
```
**Inherits from Enemy:** which inherits from Entity (multi-level inheritance)

### File: `Orc.java` (Line 11)
```java
public class Orc extends Enemy {
```
**Inherits from Enemy:** which inherits from Entity (multi-level inheritance)

**Why This is Inheritance:**
- Child classes automatically get all parent class features
- Code reuse: position, health management written once in Entity
- Clear hierarchy: Entity → Player/Enemy → Goblin/Orc

---

## 3. POLYMORPHISM 🎭

### Example 1: Overriding takeDamage()

**File: `Entity.java` (Lines 40-46) - Base Implementation**
```java
public void takeDamage(int damage) {
    health -= damage;
    if (health <= 0) {
        health = 0;
        alive = false;
    }
}
```

**File: `Goblin.java` (Lines 56-59) - Goblin Version**
```java
@Override
public void takeDamage(int damage) {
    super.takeDamage((int)(damage * 1.2f)); // Takes MORE damage
}
```

**File: `Orc.java` (Lines 55-58) - Orc Version**
```java
@Override
public void takeDamage(int damage) {
    super.takeDamage((int)(damage * 0.8f)); // Takes LESS damage
}
```

### Example 2: Abstract Methods Implementation

**File: `Entity.java` (Lines 35-37) - Abstract Declaration**
```java
public abstract void update(float delta);
public abstract void render(ShapeRenderer renderer);
public abstract Color getColor();
```

**File: `Player.java` (Lines 26-56, 59-73, 75-77) - Player Implementation**
```java
@Override
public void update(float delta) { /* Player-specific logic */ }

@Override
public void render(ShapeRenderer renderer) { /* Player-specific rendering */ }

@Override
public Color getColor() { return Color.BLUE; }
```

**File: `Goblin.java` (Lines 15-23, 25-45, 47-50) - Goblin Implementation**
```java
@Override
public void update(float delta) { /* Goblin-specific logic */ }

@Override
public void render(ShapeRenderer renderer) { /* Goblin-specific rendering */ }

@Override
public Color getColor() { return Color.GREEN; }
```

### Example 3: Polymorphic Collections

**File: `EnemySpawner.java` (Line 14)**
```java
private List<Enemy> enemies; // Can hold Goblins AND Orcs
```

**File: `EnemySpawner.java` (Lines 73-78) - Adding Different Types**
```java
Enemy enemy;
if (waveNumber > 2 && random.nextFloat() < 0.3f) {
    enemy = new Orc(x, y);
} else {
    enemy = new Goblin(x, y);
}
enemies.add(enemy); // Same list holds both types!
```

**File: `EnemySpawner.java` (Lines 106-110) - Using Polymorphically**
```java
for (Enemy enemy : enemies) {
    if (enemy.isAlive()) {
        enemy.update(delta); // Calls correct version automatically!
    }
}
```

**Why This is Polymorphism:**
- Same method name, different implementations
- Can treat different types (Goblin, Orc) as the same type (Enemy)
- Runtime decides which version of the method to call

---

## 4. ABSTRACTION 🎨

### Example 1: Abstract Class

**File: `Entity.java` (Line 12)**
```java
public abstract class Entity {
```

**Abstract Methods (Lines 35-37):**
```java
public abstract void update(float delta);
public abstract void render(ShapeRenderer renderer);
public abstract Color getColor();
```

**Why:** Defines WHAT entities must do, not HOW. Each subclass provides the HOW.

### Example 2: Another Abstract Class

**File: `Enemy.java` (Line 11)**
```java
public abstract class Enemy extends Entity {
```

**Provides common enemy functionality:**
- Lines 28-41: `moveTowardsTarget()`
- Lines 43-52: `attackTarget()`
- But still abstract - can't create Enemy directly, only Goblin or Orc

### Example 3: Interface

**File: `Spawnable.java` (Lines 7-11)**
```java
public interface Spawnable {
    void spawn();
    boolean shouldSpawn();
    float getSpawnRate();
}
```

**File: `EnemySpawner.java` (Line 13)**
```java
public class EnemySpawner implements Spawnable {
```

**Implementation (Lines 33-91):**
```java
@Override
public void spawn() { /* Implementation here */ }

@Override
public boolean shouldSpawn() { /* Implementation here */ }

@Override
public float getSpawnRate() { /* Implementation here */ }
```

**Why This is Abstraction:**
- Abstract classes force subclasses to implement certain methods
- Interfaces define contracts without any implementation
- Hides complex details from the user of the class
- Game loop doesn't need to know HOW entities update, just that they do

---

## Summary Table

| OOP Concept | Primary Files | Key Lines |
|-------------|---------------|-----------|
| **Encapsulation** | Entity.java | 14-21 (private fields)<br>57-75 (getters/setters) |
| **Inheritance** | Player.java<br>Enemy.java<br>Goblin.java<br>Orc.java | 13 (Player extends)<br>11 (Enemy extends)<br>11 (Goblin extends)<br>11 (Orc extends) |
| **Polymorphism** | Goblin.java<br>Orc.java<br>EnemySpawner.java | 56-59 (Goblin takeDamage)<br>55-58 (Orc takeDamage)<br>106-110 (polymorphic loop) |
| **Abstraction** | Entity.java<br>Enemy.java<br>Spawnable.java | 12 (abstract class)<br>35-37 (abstract methods)<br>7-11 (interface) |

---

## How to Demonstrate Each Concept

### Encapsulation
1. Open `Entity.java`
2. Show lines 14-21 (private fields)
3. Show lines 57-75 (public methods)
4. Explain: "Data is hidden, accessed only through methods"

### Inheritance
1. Open `Goblin.java`
2. Show line 11: `extends Enemy`
3. Open `Enemy.java`, show line 11: `extends Entity`
4. Explain: "Goblin inherits from Enemy, which inherits from Entity - 3 levels!"

### Polymorphism
1. Open `Goblin.java` and `Orc.java`
2. Compare their `takeDamage()` methods (different implementations)
3. Open `EnemySpawner.java`, show lines 106-110
4. Explain: "Same loop works for both Goblins and Orcs, but they behave differently"

### Abstraction
1. Open `Entity.java`
2. Show it's abstract (line 12)
3. Show abstract methods (lines 35-37)
4. Open `Player.java`, show implementations
5. Explain: "Entity says WHAT to do, Player says HOW to do it"

---

## Testing in the Game

Run the game and observe:

1. **Encapsulation**: You can't see enemy health directly - it's hidden! Only shown through health bar.

2. **Inheritance**: Notice both Player and Enemies have health bars - inherited from Entity!

3. **Polymorphism**: 
   - Attack a Goblin with SPACE - it dies quickly (takes more damage)
   - Attack an Orc with SPACE - it survives longer (takes less damage)
   - Same attack, different results!

4. **Abstraction**: The game just calls update() and render() - it doesn't care if it's a Goblin or Orc!

