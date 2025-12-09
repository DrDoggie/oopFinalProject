# Medieval Fantasy Knight Game

A [libGDX](https://libgdx.com/) game demonstrating the 4 fundamental Object-Oriented Programming concepts.

> 📚 **New here? Start with [INDEX.md](INDEX.md) for complete documentation guide!**

## Game Description

Play as a brave Knight defending against waves of Goblins and Orcs in this medieval fantasy battle game!

### How to Play
- **WASD or Arrow Keys**: Move your knight
- **SPACE**: Attack nearby enemies
- **R**: Restart (when game over)

### Gameplay
- Survive increasingly difficult waves of enemies
- Defeat Goblins (green, fast but weak) and Orcs (dark red, slow but strong)
- Each wave spawns more enemies faster
- Score points: 10 for Goblins, 20 for Orcs

## OOP Concepts Demonstrated

This game is designed to clearly demonstrate all 4 OOP concepts:

### 1. **Encapsulation**
- All entity properties (position, health, speed) are **private**
- Access only through **public getters and setters**
- See: `Entity.java`

### 2. **Inheritance**
- Class hierarchy: `Entity` → `Player` and `Enemy` → `Goblin` & `Orc`
- Reuses common code and creates logical relationships
- See: All entity classes

### 3. **Polymorphism**
- Different entities respond differently to the same method calls
- Example: `takeDamage()` works differently for Goblins (weaker) vs Orcs (tougher)
- List of `Enemy` objects can contain both Goblins and Orcs
- See: `Enemy.java`, `Goblin.java`, `Orc.java`

### 4. **Abstraction**
- Abstract classes (`Entity`, `Enemy`) define structure without full implementation
- Interface (`Spawnable`) defines contracts
- Hides complex implementation details
- See: `Entity.java`, `Enemy.java`, `Spawnable.java`

📖 **For detailed OOP explanations, see [OOP_CONCEPTS.md](OOP_CONCEPTS.md)**

## Project Structure

```
Entity (abstract) - Base for all game objects
├── Player - The Knight character
└── Enemy (abstract) - Base for all enemies
    ├── Goblin - Fast, weak enemy
    └── Orc - Slow, strong enemy

Spawnable (interface) - Contract for spawnable objects
└── EnemySpawner - Manages enemy waves

FirstScreen - Main game logic
MyGame - Game entry point
```

## Platforms

- `core`: Main module with the application logic shared by all platforms.
- `lwjgl3`: Primary desktop platform using LWJGL3; was called 'desktop' in older docs.

## Gradle

This project uses [Gradle](https://gradle.org/) to manage dependencies.
The Gradle wrapper was included, so you can run Gradle tasks using `gradlew.bat` or `./gradlew` commands.
Useful Gradle tasks and flags:

- `--continue`: when using this flag, errors will not stop the tasks from running.
- `--daemon`: thanks to this flag, Gradle daemon will be used to run chosen tasks.
- `--offline`: when using this flag, cached dependency archives will be used.
- `--refresh-dependencies`: this flag forces validation of all dependencies. Useful for snapshot versions.
- `build`: builds sources and archives of every project.
- `cleanEclipse`: removes Eclipse project data.
- `cleanIdea`: removes IntelliJ project data.
- `clean`: removes `build` folders, which store compiled classes and built archives.
- `eclipse`: generates Eclipse project data.
- `idea`: generates IntelliJ project data.
- `lwjgl3:jar`: builds application's runnable jar, which can be found at `lwjgl3/build/libs`.
- `lwjgl3:run`: starts the application.
- `test`: runs unit tests (if any).

Note that most tasks that are not specific to a single project can be run with `name:` prefix, where the `name` should be replaced with the ID of a specific project.
For example, `core:clean` removes `build` folder only from the `core` project.
