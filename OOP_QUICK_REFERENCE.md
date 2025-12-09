# OOP Concepts - Quick Reference

## 1. ENCAPSULATION 🔒

**What**: Hiding internal data and providing controlled access through methods.

**Where to Find**:
- **Entity.java** - Lines 14-21 (private fields)
- **Entity.java** - Lines 57-75 (public getters/setters)

**Example**:
```java
// PRIVATE fields - cannot be accessed directly from outside
private float x;
private float y;
private int health;

// PUBLIC methods - controlled access
public float getX() { return x; }
public void setX(float x) { this.x = x; }
```

**Why It Matters**: Protects data from unauthorized changes and allows validation.

---

## 2. INHERITANCE 👨‍👦

**What**: Creating new classes based on existing ones, inheriting their features.

**Where to Find**:
- **Player.java** extends Entity
- **Enemy.java** extends Entity
- **Goblin.java** extends Enemy
- **Orc.java** extends Enemy

**Class Hierarchy**:
```
Entity (grandparent)
  ├── Player (child)
  └── Enemy (child/parent)
        ├── Goblin (grandchild)
        └── Orc (grandchild)
```

**Example**:
```java
// Parent class
public abstract class Entity {
    private float x, y;
    private int health;
    // ... common fields and methods
}

// Child class inherits everything from Entity
public class Player extends Entity {
    private int attackDamage; // Plus Player-specific fields
}
```

**Why It Matters**: Reuses code, creates logical relationships, makes code more organized.

---

## 3. POLYMORPHISM 🎭

**What**: Same method name, different behaviors in different classes.

**Where to Find**:
- **Goblin.takeDamage()** - Takes MORE damage (line 56)
- **Orc.takeDamage()** - Takes LESS damage (line 55)
- **EnemySpawner** - List of different enemy types treated uniformly (line 106)

**Example 1 - Method Overriding**:
```java
// In Goblin.java - Goblins are weak
@Override
public void takeDamage(int damage) {
    super.takeDamage((int)(damage * 1.2f)); // Takes 20% MORE damage
}

// In Orc.java - Orcs are tough
@Override
public void takeDamage(int damage) {
    super.takeDamage((int)(damage * 0.8f)); // Takes 20% LESS damage
}
```

**Example 2 - Polymorphic Collections**:
```java
// List holds BOTH Goblins and Orcs
List<Enemy> enemies = new ArrayList<>();
enemies.add(new Goblin(x, y));
enemies.add(new Orc(x, y));

// Call same method on different types
for (Enemy enemy : enemies) {
    enemy.update(delta);  // Calls correct version automatically!
}
```

**Why It Matters**: Write flexible code that works with multiple types. Easy to add new types without changing existing code.

---

## 4. ABSTRACTION 🎨

**What**: Hiding complex details, showing only essential features.

**Where to Find**:
- **Entity.java** - Abstract class (lines 12-76)
- **Enemy.java** - Abstract class (lines 11-69)
- **Spawnable.java** - Interface (lines 7-11)

**Example 1 - Abstract Class**:
```java
public abstract class Entity {
    // Abstract methods - NO implementation here
    public abstract void update(float delta);
    public abstract void render(ShapeRenderer renderer);
    
    // Concrete method - HAS implementation
    public void takeDamage(int damage) {
        health -= damage;
    }
}

// Subclass MUST implement abstract methods
public class Player extends Entity {
    @Override
    public void update(float delta) {
        // Player-specific update logic
    }
}
```

**Example 2 - Interface**:
```java
// Interface defines WHAT to do, not HOW
public interface Spawnable {
    void spawn();
    boolean shouldSpawn();
    float getSpawnRate();
}

// Class defines HOW to do it
public class EnemySpawner implements Spawnable {
    @Override
    public void spawn() {
        // Actual spawning logic here
    }
}
```

**Why It Matters**: Reduces complexity, enforces contracts, makes code easier to understand and extend.

---

## How They Work Together in This Game

1. **Encapsulation** protects each entity's data
   - Player health, position, etc. are private
   - Changed only through controlled methods

2. **Inheritance** creates a hierarchy
   - Entity → Player
   - Entity → Enemy → Goblin/Orc
   - Common code lives in parent classes

3. **Polymorphism** allows different behaviors
   - Same method calls work on all enemies
   - Each enemy type behaves differently
   - Easy to add new enemy types

4. **Abstraction** hides complexity
   - Game loop doesn't need to know HOW enemies update
   - Just calls `enemy.update()` and the right thing happens
   - Interfaces define contracts

---

## Visual Summary

```
┌─────────────────────────────────────────────────────┐
│                   ABSTRACTION                       │
│  Abstract classes & interfaces define contracts    │
│                                                     │
│  ┌───────────────────────────────────────────┐    │
│  │           ENCAPSULATION                    │    │
│  │   Private fields, public methods           │    │
│  │                                            │    │
│  │  ┌──────────────────────────────────┐    │    │
│  │  │      INHERITANCE                 │    │    │
│  │  │  Entity → Player, Enemy          │    │    │
│  │  │  Enemy → Goblin, Orc             │    │    │
│  │  │                                  │    │    │
│  │  │  ┌────────────────────────┐    │    │    │
│  │  │  │   POLYMORPHISM          │    │    │    │
│  │  │  │ Same method, different  │    │    │    │
│  │  │  │ behavior for each type  │    │    │    │
│  │  │  └────────────────────────┘    │    │    │
│  │  └──────────────────────────────────┘    │    │
│  └───────────────────────────────────────────┘    │
└─────────────────────────────────────────────────────┘
```

---

## Testing Your Understanding

Run the game and observe:

1. **Encapsulation**: Try to access `player.x` directly in your mind - you can't! Must use `player.getX()`

2. **Inheritance**: Notice how Player and Enemy both have health, position, movement - inherited from Entity

3. **Polymorphism**: Watch how Goblins die faster (weaker) but Orcs survive longer (tougher) - same `takeDamage()` call, different results!

4. **Abstraction**: The game loop just calls `update()` and `render()` on entities - it doesn't care if it's a Goblin or Orc, the right thing happens automatically!

---

## Key Takeaways

- **Encapsulation** = Data hiding + controlled access
- **Inheritance** = Parent → Child relationship
- **Polymorphism** = Same interface, different implementations
- **Abstraction** = Hide complexity, show only essentials

**Together they create**: Maintainable, extensible, organized code! 🎉

