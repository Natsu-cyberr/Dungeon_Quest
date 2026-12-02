# Dungeon Quest

A console dungeon game written in Java for the ITM 201 group project.
Find the key, fight or avoid monsters, and reach the exit.


## Team

| Member | Part | Methods |
|---|---|---|
| Sou Pitin | Map and movement | `createMap()`, `findPlayerStart()`, `movePlayer()`, `handleTile()`, `moveTo()` |
| Rin Vattanak | Display | `printIntro()`, `printMap()`, `printStatus()`, `printFightStatus()`, `printEnding()` |
| Kong Vanndethhanarath | Input and utilities | `readValidChoice()`, `handleChoice()`, `isInsideMap()`, `drinkPotion()`, `randomInRange()` |
| Sear Kimsan | Game loop and combat | `main()`, `playGame()`, `fightMonster()`, `playerAttacks()`, `monsterAttacks()` |

Each method has a `// Written by:` comment with its author.

## How to play

Find the key (`K`), then reach the exit (`E`). The exit is locked until you have a key.

| Key | Action |
|---|---|
| `W` / `A` / `S` / `D` | Move up / left / down / right |
| `H` | Drink a potion |
| `Q` | Quit |

During a fight:

| Key | Action |
|---|---|
| `F` | Fight |
| `H` | Drink a potion |
| `R` | Run away (the monster gets one last hit) |

### Map symbols

| Symbol | Meaning |
|---|---|
| `@` | You |
| `#` | Wall |
| `.` | Floor |
| `M` | Monster |
| `P` | Potion |
| `K` | Key |
| `E` | Exit |

## Game rules

- You start with 30 HP and 1 potion.
- A potion heals 10 HP, up to the maximum of 30. It is not used if you are already at full HP.
- You deal 2 to 6 damage per hit.
- Walking into a wall does not count as a step.
- Each monster is random:

| Monster | HP | Max damage |
|---|---|---|
| Goblin | 8 | 4 |
| Skeleton | 12 | 5 |
| Cave Troll | 18 | 7 |

- Monsters hit for 1 up to their max damage.
- If you run away or lose, you stay on your current square.
- You win by reaching the exit with the key. The game shows your step count.
- You lose if your HP reaches 0.

## Code overview

| Section | What it does |
|---|---|
| Globals | Map, tile symbols, player stats, and parallel arrays for monsters |
| Setup | `main()` builds the map, finds the player, shows the intro |
| Game loop | `playGame()` draws, asks for input, and acts until win, death or quit |
| Movement | `movePlayer()` checks walls, the locked exit and monsters, then moves |
| Combat | `fightMonster()` runs turns of fight, potion or run |
| Input | `readValidChoice()` only accepts one valid letter, so bad input cannot crash the game |
