# Medieval Fantasy Game - OOP Concepts Documentation

## Game Overview
A simple 2D medieval fantasy game where you play as a Knight fighting against waves of Goblins and Orcs.

### Controls
- **WASD or Arrow Keys**: Move the knight
- **SPACE**: Attack nearby enemies
- **R**: Restart game (when game over)

### Gameplay
- Survive waves of enemies
- Each wave spawns more enemies and they spawn faster
- Goblins (green) are weaker and faster
- Orcs (dark red) are stronger and slower but deal more damage
- Score points by defeating enemies

---

## The 4 OOP Concepts Demonstrated

### 1. ENCAPSULATION
**Definition**: Hiding internal state and requiring all interaction through methods (getters/setters).

**Implementation**:
- **Entity.java**: All fields (x, y, width, height, health, speed) are **private**
- Access is only through **public getters and setters**
- Example:
  ```java
  private float x;           // Private field
  public float getX() { return x; }    // Public getter
  public void setX(float x) { this.x = x; }  // Public setter
  ```
- This protects the internal state from unauthorized access and modification

**Benefits**:
- Data integrity (can add validation in setters)
- Flexibility to change internal implementation without affecting other code
- Better control over how data is accessed and modified

---

### 2. INHERITANCE
**Definition**: Creating new classes based on existing classes, inheriting their properties and methods.

**Implementation**:
- **Entity.java** (Base/Parent class)
  - Abstract class with common properties: position, health, speed
  - Provides basic functionality for all game entities

- **Player.java** extends Entity
  - Inherits all Entity properties and methods
  - Represents the Knight character

- **Enemy.java** extends Entity
  - Inherits all Entity properties and methods
  - Adds enemy-specific features (attack damage, targeting)

- **Goblin.java** extends Enemy
  - Inherits from Enemy (which inherits from Entity)
  - Implements goblin-specific behavior

- **Orc.java** extends Enemy
  - Inherits from Enemy (which inherits from Entity)
  - Implements orc-specific behavior

**Hierarchy**:
```
Entity (abstract)
  ├── Player
  └── Enemy (abstract)
        ├── Goblin
        └── Orc
```

**Benefits**:
- Code reuse (don't repeat common functionality)
- Organized class hierarchy
- Easier to maintain and extend

---

### 3. POLYMORPHISM
**Definition**: The ability of different classes to be treated as instances of the same parent class, with each responding differently to the same method calls.

**Implementation**:

1. **Method Overriding**:
   - All entities override `render()`, `update()`, and `getColor()` methods
   - Each entity type provides its own implementation:
     - Player renders as blue knight with gold helmet
     - Goblin renders as green with ears
     - Orc renders as dark red with tusks

2. **Different Behavior for Same Method**:
   - `takeDamage()` method behaves differently for each enemy type:
     ```java
     // Goblin.java - takes MORE damage (weaker)
     public void takeDamage(int damage) {
         super.takeDamage((int)(damage * 1.2f));
     }
     
     // Orc.java - takes LESS damage (tougher)
     public void takeDamage(int damage) {
         super.takeDamage((int)(damage * 0.8f));
     }
     ```

3. **List of Base Type Holding Different Subtypes**:
   - EnemySpawner manages `List<Enemy>` containing both Goblins and Orcs
   - Can call `update()` and `render()` on all enemies polymorphically:
     ```java
     for (Enemy enemy : enemies) {
         enemy.update(delta);  // Calls correct update for Goblin or Orc
         enemy.render(renderer); // Calls correct render for Goblin or Orc
     }
     ```

**Benefits**:
- Treat different types uniformly
- Easy to add new enemy types without changing existing code
- More flexible and extensible code

---

### 4. ABSTRACTION
**Definition**: Hiding complex implementation details and showing only necessary features.

**Implementation**:

1. **Abstract Classes**:
   - **Entity.java**: Abstract base class
     ```java
     public abstract void update(float delta);
     public abstract void render(ShapeRenderer renderer);
     public abstract Color getColor();
     ```
   - Forces subclasses to implement these methods
   - Provides contract that all entities must follow

   - **Enemy.java**: Abstract enemy class
     - Defines common enemy behavior
     - Subclasses must implement specific enemy types

2. **Interface**:
   - **Spawnable.java**: Interface for spawnable objects
     ```java
     public interface Spawnable {
         void spawn();
         boolean shouldSpawn();
         float getSpawnRate();
     }
     ```
   - **EnemySpawner** implements this interface
   - Defines what a spawnable object must do, not how

3. **Information Hiding**:
   - Game logic doesn't need to know HOW an enemy moves or renders
   - Just calls `update()` and `render()` - the implementation is hidden
   - FirstScreen doesn't need to know enemy spawning details
   - Just uses EnemySpawner which handles the complexity

**Benefits**:
- Reduces complexity by hiding details
- Easier to understand and use classes
- Enforces consistent behavior across implementations
- Changes to implementation don't affect code using the abstraction

---

## How All Concepts Work Together

1. **Encapsulation** protects each entity's data
2. **Inheritance** creates a hierarchy of related classes
3. **Polymorphism** allows treating different entities uniformly while maintaining their unique behaviors
4. **Abstraction** hides complexity and enforces contracts

This creates a well-structured, maintainable, and extensible game architecture where:
- Adding new enemy types is easy (just extend Enemy)
- Game logic is simple (doesn't need to know about specific implementations)
- Each class has clear responsibilities
- Code is reusable and organized

---

## Code Structure

```
Entity.java         - Abstract base class (Abstraction, Encapsulation)
├── Player.java     - Knight character (Inheritance, Polymorphism)
└── Enemy.java      - Abstract enemy (Inheritance, Abstraction)
    ├── Goblin.java - Goblin enemy (Inheritance, Polymorphism)
    └── Orc.java    - Orc enemy (Inheritance, Polymorphism)

Spawnable.java      - Spawnable interface (Abstraction)
└── EnemySpawner.java - Spawns enemies (Abstraction, Polymorphism)

FirstScreen.java    - Main game screen (uses all concepts)
MyGame.java        - Game entry point
```

---

## Running the Game

Use Gradle to run the game:
```
./gradlew lwjgl3:run
```

Or on Windows:
```
gradlew.bat lwjgl3:run
```

