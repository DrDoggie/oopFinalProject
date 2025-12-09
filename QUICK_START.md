# Quick Start Guide

## Running the Game

### Using Gradle (Recommended)

**Windows:**
```bash
gradlew.bat lwjgl3:run
```

**Mac/Linux:**
```bash
./gradlew lwjgl3:run
```

### Building JAR

To create a standalone executable JAR:
```bash
gradlew.bat lwjgl3:jar
```

The JAR will be in `lwjgl3/build/libs/`

## Game Controls

| Key | Action |
|-----|--------|
| W / ↑ | Move Up |
| S / ↓ | Move Down |
| A / ← | Move Left |
| D / → | Move Right |
| SPACE | Attack |
| R | Restart (when game over) |

## Game Mechanics

### Your Knight (Blue)
- **Health**: 100 HP
- **Speed**: Fast
- **Attack Damage**: 25
- **Attack Cooldown**: 0.5 seconds

### Enemies

**Goblin (Green)**
- **Health**: 50 HP
- **Speed**: 80 (faster than Knight)
- **Attack Damage**: 10
- **Special**: Takes 20% MORE damage (weaker defense)
- **Score**: 10 points

**Orc (Dark Red)**
- **Health**: 100 HP
- **Speed**: 60 (slower than Knight)
- **Attack Damage**: 20
- **Special**: Takes 20% LESS damage (tougher armor)
- **Score**: 20 points
- **Appears**: Starting from Wave 3

### Wave System
- Each wave spawns more enemies
- Spawn rate increases each wave
- Enemies spawn from screen edges
- Must defeat all enemies to advance to next wave

## Tips & Strategy

1. **Keep Moving**: Don't let enemies surround you
2. **Attack Wisely**: Wait for attack cooldown to reset
3. **Prioritize Orcs**: They're worth more points but tougher
4. **Use the Space**: Kite enemies around the screen
5. **Watch Your Health**: No healing, so avoid damage!

## Code Structure (For OOP Reference)

```
core/src/main/java/com/github/DrDoggie/finalProject/
├── Entity.java          - Abstract base class (Encapsulation + Abstraction)
├── Player.java          - Knight (Inheritance + Polymorphism)
├── Enemy.java           - Enemy base (Inheritance + Abstraction)
├── Goblin.java          - Goblin enemy (Inheritance + Polymorphism)
├── Orc.java             - Orc enemy (Inheritance + Polymorphism)
├── Spawnable.java       - Spawnable interface (Abstraction)
├── EnemySpawner.java    - Wave manager (Implements Spawnable)
├── FirstScreen.java     - Main game screen
└── MyGame.java          - Game entry point
```

## Troubleshooting

**Game won't start?**
- Ensure Java 8+ is installed
- Try running `gradlew.bat clean` first, then run again

**Performance issues?**
- The game uses simple shapes, should run smoothly
- Check your graphics drivers are up to date

**Need to understand the OOP concepts?**
- Read [OOP_CONCEPTS.md](OOP_CONCEPTS.md) for detailed explanations
- Each class file has comments explaining which OOP concept it demonstrates

## Modifying the Game

Want to add your own enemy type?

1. Create a new class extending `Enemy`
2. Implement the abstract methods: `update()`, `render()`, `getColor()`
3. Optionally override `takeDamage()` for unique behavior
4. Add spawning logic in `EnemySpawner.spawn()`

Example:
```java
public class Dragon extends Enemy {
    public Dragon(float x, float y) {
        super(x, y, 60, 60, 200, 40, 30, 2.0f);
    }
    
    @Override
    public void update(float delta) { /* ... */ }
    
    @Override
    public void render(ShapeRenderer renderer) { /* ... */ }
    
    @Override
    public Color getColor() {
        return Color.RED;
    }
}
```

This demonstrates **INHERITANCE** and **POLYMORPHISM**!

