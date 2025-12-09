# Class Diagram - Visual Guide

## 🏗️ Class Hierarchy (Inheritance)

```
┌─────────────────────────────────────────────────────────────┐
│                        Entity (Abstract)                     │
│  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━  │
│  - x: float                                                  │
│  - y: float                                                  │
│  - width: float                                              │
│  - height: float                                             │
│  - health: int                                               │
│  - maxHealth: int                                            │
│  - speed: float                                              │
│  - alive: boolean                                            │
│  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━  │
│  + abstract update(delta: float): void                       │
│  + abstract render(renderer: ShapeRenderer): void            │
│  + abstract getColor(): Color                                │
│  + takeDamage(damage: int): void                             │
│  + collidesWith(other: Entity): boolean                      │
│  + getters/setters...                                        │
└─────────────────────────────────────────────────────────────┘
                    ▲                        ▲
                    │                        │
                    │                        │
        ┌───────────┴──────────┐   ┌────────┴─────────────┐
        │                      │   │                      │
        │                      │   │                      │
┌───────┴────────┐   ┌────────┴───────────────────────────┴──┐
│     Player     │   │         Enemy (Abstract)               │
│  ━━━━━━━━━━━━  │   │  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━  │
│  - attackDamage│   │  # attackDamage: int                   │
│  - attackCool  │   │  # attackCooldown: float               │
│  - attackTimer │   │  # attackTimer: float                  │
│  ━━━━━━━━━━━━  │   │  # target: Player                      │
│  + update()    │   │  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━  │
│  + render()    │   │  + setTarget(target: Player): void     │
│  + getColor()  │   │  # moveTowardsTarget(delta: float)     │
│  + attack()    │   │  # attackTarget(delta: float)          │
└────────────────┘   │  # drawHealthBar(renderer)             │
                     └────────────────────────────────────────┘
                                  ▲           ▲
                                  │           │
                        ┌─────────┴───┐   ┌──┴────────┐
                        │             │   │           │
                  ┌─────┴──────┐  ┌──┴───┴────┐      │
                  │   Goblin   │  │    Orc    │      │
                  │  ━━━━━━━━  │  │  ━━━━━━━  │      │
                  │ + update() │  │ + update()│      │
                  │ + render() │  │ + render()│      │
                  │ +getColor()│  │ +getColor()│      │
                  │ +takeDmg() │  │ +takeDmg()│      │
                  └────────────┘  └───────────┘      │
```

## 🎯 Interface Implementation

```
┌──────────────────────────────────────┐
│   «interface» Spawnable              │
│  ══════════════════════════════════  │
│  + spawn(): void                     │
│  + shouldSpawn(): boolean            │
│  + getSpawnRate(): float             │
└──────────────────────────────────────┘
                ▲
                │
                │ implements
                │
┌───────────────┴──────────────────────┐
│       EnemySpawner                   │
│  ──────────────────────────────────  │
│  - enemies: List<Enemy>              │
│  - player: Player                    │
│  - spawnTimer: float                 │
│  - spawnRate: float                  │
│  - waveNumber: int                   │
│  ──────────────────────────────────  │
│  + spawn(): void                     │
│  + shouldSpawn(): boolean            │
│  + getSpawnRate(): float             │
│  + update(delta: float): void        │
│  + getEnemies(): List<Enemy>         │
│  + getWaveNumber(): int              │
└──────────────────────────────────────┘
```

## 📊 OOP Concepts Visualization

### 1. ENCAPSULATION 🔒
```
┌─────────────────────────────────────┐
│           Entity Class              │
│                                     │
│  ┌───────────────────────┐         │
│  │   PRIVATE FIELDS      │  🔒     │
│  │   - x: float          │         │
│  │   - y: float          │         │
│  │   - health: int       │         │
│  └───────────────────────┘         │
│             │                       │
│             ▼                       │
│  ┌───────────────────────┐         │
│  │   PUBLIC METHODS      │  🔓     │
│  │   + getX(): float     │         │
│  │   + setX(x: float)    │         │
│  │   + getHealth(): int  │         │
│  └───────────────────────┘         │
│                                     │
│  ❌ Cannot access: entity.x         │
│  ✅ Can access: entity.getX()       │
└─────────────────────────────────────┘
```

### 2. INHERITANCE 👨‍👦
```
    Entity (has: position, health, speed)
       │
       ├─► Player inherits ALL Entity features
       │     └─► PLUS: attackDamage, attack()
       │
       └─► Enemy inherits ALL Entity features
             └─► PLUS: target, moveTowardsTarget()
                   │
                   ├─► Goblin inherits ALL Enemy + Entity features
                   │     └─► PLUS: specific render(), takeDamage()
                   │
                   └─► Orc inherits ALL Enemy + Entity features
                         └─► PLUS: specific render(), takeDamage()
```

### 3. POLYMORPHISM 🎭
```
Same Method Call → Different Behaviors

player.attack(enemy) → enemy.takeDamage(25)
                           │
                           ├─► If Goblin:
                           │      takes 25 * 1.2 = 30 damage
                           │      (dies quickly)
                           │
                           └─► If Orc:
                                  takes 25 * 0.8 = 20 damage
                                  (survives longer)

Same method, different implementation!
```

```
Polymorphic Collection:

List<Enemy> enemies = [
    Goblin(x1, y1),  ◄─┐
    Orc(x2, y2),     ◄─┼─ Different types
    Goblin(x3, y3),  ◄─┤   in same list!
    Orc(x4, y4)      ◄─┘
]

for (Enemy e : enemies) {
    e.update(delta);  ◄─── Calls correct version automatically!
    e.render(shape);
}
```

### 4. ABSTRACTION 🎨
```
Abstract Class:
┌─────────────────────────────────────┐
│   Entity (Abstract)                 │
│                                     │
│   ┌───────────────────────────┐    │
│   │  ABSTRACT METHODS         │    │
│   │  (no implementation)      │    │
│   │                           │    │
│   │  abstract update()        │    │
│   │  abstract render()        │    │
│   │  abstract getColor()      │    │
│   └───────────────────────────┘    │
│                                     │
│   Says WHAT to do, not HOW         │
│   Subclasses provide the HOW       │
└─────────────────────────────────────┘

Interface:
┌─────────────────────────────────────┐
│   Spawnable (Interface)             │
│                                     │
│   spawn()                           │
│   shouldSpawn()                     │
│   getSpawnRate()                    │
│                                     │
│   Defines contract - no code!      │
│   Implementers provide code         │
└─────────────────────────────────────┘
```

## 🎮 Runtime Example

```
Game Loop (FirstScreen):

1. Player presses SPACE near Goblin
   │
   └─► player.attack(goblin)
         │
         └─► goblin.takeDamage(25)
               │
               └─► Goblin overrides takeDamage:
                   super.takeDamage(25 * 1.2)
                   = 30 damage
                   Goblin health: 50 → 20
                   
2. Player presses SPACE near Orc
   │
   └─► player.attack(orc)
         │
         └─► orc.takeDamage(25)
               │
               └─► Orc overrides takeDamage:
                   super.takeDamage(25 * 0.8)
                   = 20 damage
                   Orc health: 100 → 80

Same attack() method, different results! ← POLYMORPHISM
```

## 🔄 Data Flow

```
User Input → Player → Collision → Enemy → Update State
    │           │          │         │
    WASD     move()    attack()  takeDamage()
                                      │
                         ┌────────────┴────────────┐
                         │                         │
                    Goblin impl.              Orc impl.
                    (more dmg)              (less dmg)
                         │                         │
                         └──────────┬──────────────┘
                                    │
                              Health Update
                                    │
                                  Render
```

## 📝 Summary

| Concept | Visual Representation |
|---------|----------------------|
| **Encapsulation** | 🔒 Private box with 🔓 public gateway |
| **Inheritance** | 👨‍👦 Parent → Child relationship tree |
| **Polymorphism** | 🎭 Same mask, different actors |
| **Abstraction** | 🎨 Blueprint without construction details |

---

**This game demonstrates all 4 concepts working together in a real, playable application!**

