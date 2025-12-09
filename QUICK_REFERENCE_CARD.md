# 🎮 QUICK REFERENCE CARD

## Run the Game
```bash
gradlew.bat lwjgl3:run
```

## Controls
| Key | Action |
|-----|--------|
| W/↑ | Move Up |
| S/↓ | Move Down |
| A/← | Move Left |
| D/→ | Move Right |
| SPACE | Attack |
| R | Restart |

## Characters
| Character | Color | Stats |
|-----------|-------|-------|
| 🛡️ Knight | Blue | HP: 100, Speed: 200, Damage: 25 |
| 👹 Goblin | Green | HP: 50, Speed: 80, Damage: 10, Worth: 10pts |
| 🧌 Orc | Red | HP: 100, Speed: 60, Damage: 20, Worth: 20pts |

## OOP Concepts Quick Finder

### 🔒 Encapsulation
**File**: `Entity.java`
**Lines**: 14-21 (private), 57-75 (getters/setters)
**Example**:
```java
private float x;
public float getX() { return x; }
```

### 👨‍👦 Inheritance
**Files**: All entity classes
**Example**:
```java
public class Player extends Entity
public class Goblin extends Enemy
```

### 🎭 Polymorphism
**Files**: `Goblin.java` (line 56), `Orc.java` (line 55)
**Example**:
```java
// Goblin - takes MORE damage
@Override
public void takeDamage(int damage) {
    super.takeDamage((int)(damage * 1.2f));
}

// Orc - takes LESS damage
@Override
public void takeDamage(int damage) {
    super.takeDamage((int)(damage * 0.8f));
}
```

### 🎨 Abstraction
**Files**: `Entity.java`, `Spawnable.java`
**Example**:
```java
public abstract class Entity {
    public abstract void update(float delta);
}

public interface Spawnable {
    void spawn();
}
```

## Documentation Files

| File | Purpose |
|------|---------|
| INDEX.md | Documentation guide |
| PROJECT_SUMMARY.md | Complete overview |
| OOP_QUICK_REFERENCE.md | OOP explained simply |
| OOP_CODE_LOCATIONS.md | Where to find code |
| CLASS_DIAGRAM.md | Visual diagrams |
| TEACHING_GUIDE.md | For educators |
| QUICK_START.md | How to play |

## File Locations

```
core/src/main/java/.../finalProject/
├── Entity.java          (Base class)
├── Player.java          (Knight)
├── Enemy.java           (Enemy base)
├── Goblin.java          (Goblin)
├── Orc.java             (Orc)
├── Spawnable.java       (Interface)
├── EnemySpawner.java    (Spawner)
├── FirstScreen.java     (Game)
└── MyGame.java          (Entry)
```

## Class Hierarchy
```
Entity (abstract)
  ├── Player
  └── Enemy (abstract)
        ├── Goblin
        └── Orc

Spawnable (interface)
  └── EnemySpawner
```

## Common Tasks

### Build the project
```bash
gradlew.bat build
```

### Clean and rebuild
```bash
gradlew.bat clean build
```

### Create JAR
```bash
gradlew.bat lwjgl3:jar
```

### Run tests
```bash
gradlew.bat test
```

## Troubleshooting

**Game won't start?**
- Check Java version: `java -version`
- Clean: `gradlew.bat clean`
- Rebuild: `gradlew.bat build`
- Run: `gradlew.bat lwjgl3:run`

**Build errors?**
- Check for typos
- Verify all imports
- Clean and rebuild

## Study Path

1. Read INDEX.md
2. Read PROJECT_SUMMARY.md
3. Read OOP_QUICK_REFERENCE.md
4. Play the game
5. Read OOP_CONCEPTS.md
6. Study the code

## Remember

- 🔒 **Encapsulation** = Hide data
- 👨‍👦 **Inheritance** = Reuse code
- 🎭 **Polymorphism** = Different behaviors
- 🎨 **Abstraction** = Hide complexity

---

**Print this card for quick reference!**

