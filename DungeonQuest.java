import java.util.Scanner;

public class DungeonQuest {

    static Scanner input = new Scanner(System.in);

    // ===== THE WORLD =====
    static char[][] map;
    static final char WALL_TILE = '#';
    static final char FLOOR_TILE = '.';
    static final char PLAYER_TILE = '@';
    static final char MONSTER_TILE = 'M';
    static final char POTION_TILE = 'P';
    static final char KEY_TILE = 'K';
    static final char EXIT_TILE = 'E';

    // ===== PLAYER STATE =====
    static final int MAX_PLAYER_HP = 30;
    static final int POTION_HEAL = 10;
    static final int PLAYER_MIN_DAMAGE = 2;
    static final int PLAYER_MAX_DAMAGE = 6;
    static int playerRow, playerCol;
    static int playerHp = MAX_PLAYER_HP;
    static int potionCount = 1;
    static int keyCount = 0;
    static int stepCount = 0;
    static boolean hasWon = false;
    static boolean hasQuit = false;

    // ===== MONSTER STATS (same index = same monster type) =====
    static String[] monsterNames = {"Goblin", "Skeleton", "Cave Troll"};
    static int[] monsterStartHp = {8, 12, 18};
    static int[] monsterMaxDamage = {4, 5, 7};

    // Does: creates the 10x10 map using symbols for wall, floor, player, monster, potion, key and exit.
    // Written by: Sou Pitin
    static void createMap() {
        map = new char[][] {
                "##########".toCharArray(),
                "#@...#...#".toCharArray(),
                "#.##.#.#.#".toCharArray(),
                "#.#M..#P.#".toCharArray(),
                "#.#.###..#".toCharArray(),
                "#P#...M..#".toCharArray(),
                "#.###.####".toCharArray(),
                "#...M.#K.#".toCharArray(),
                "#.#...M.E#".toCharArray(),
                "##########".toCharArray()
        };
    }

    // Does: searches the map for the player symbol and stores its row and column.
    // Written by: Sou Pitin
    static void findPlayerStart() {
        for (int row = 0; row < map.length; row++) {
            for (int col = 0; col < map[row].length; col++) {
                if (map[row][col] == PLAYER_TILE) {
                    playerRow = row;
                    playerCol = col;
                }
            }
        }
    }

    // Does: tries to move the player one square; handles walls, the locked exit and monsters.
    //       Walking into a wall changes nothing and does not count a step.
    // Written by: Sou Pitin
    static void movePlayer(int rowChange, int colChange) {
        int newRow = playerRow + rowChange;
        int newCol = playerCol + colChange;

        if (!isInsideMap(newRow, newCol) || map[newRow][newCol] == WALL_TILE) {
            System.out.println("A wall blocks your way.");
            return;
        }
        char targetTile = map[newRow][newCol];
        if (targetTile == EXIT_TILE && keyCount == 0) {
            System.out.println("The exit is locked. Find the key (K) first!");
            return;
        }
        if (targetTile == MONSTER_TILE && !fightMonster()) {
            return;                            // ran away or died: stay where you are
        }
        handleTile(targetTile);
        moveTo(newRow, newCol);
    }

    // Does: applies the effect of the square the player steps on (key, potion or exit).
    // Written by: Sou Pitin
    static void handleTile(char tile) {
        if (tile == KEY_TILE) {
            keyCount++;
            System.out.println("You found the key!");
        } else if (tile == POTION_TILE) {
            potionCount++;
            System.out.println("You picked up a potion.");
        } else if (tile == EXIT_TILE) {
            hasWon = true;
        }
    }

    // Does: moves the player symbol to the new square, leaves floor behind, and counts a step.
    // Written by: Sou Pitin
    static void moveTo(int newRow, int newCol) {
        map[playerRow][playerCol] = FLOOR_TILE;
        playerRow = newRow;
        playerCol = newCol;
        map[playerRow][playerCol] = PLAYER_TILE;
        stepCount++;
    }

    // Does: prints the title, the controls and the legend that explains the map symbols.
    // Written by: Rin Vattanak
    static void printIntro() {
        System.out.println("=====================================");
        System.out.println("           DUNGEON QUEST");
        System.out.println("=====================================");
        System.out.println("Find the key (K), then reach the exit (E).");
        System.out.println("Controls: W/A/S/D = move, H = drink potion, Q = quit");
        System.out.println("@ you   # wall   M monster   P potion   K key   E exit");
        System.out.println();
    }

    // Does: prints the map, one row per line, with a blank line above for readability.
    // Written by: Rin Vattanak
    static void printMap() {
        System.out.println();
        for (int row = 0; row < map.length; row++) {
            for (int col = 0; col < map[row].length; col++) {
                System.out.print(map[row][col]);
            }
            System.out.println();
        }
    }

    // Does: prints the status line (HP, potions, keys, steps).
    // Written by: Rin Vattanak
    static void printStatus() {
        System.out.println("HP: " + playerHp + "/" + MAX_PLAYER_HP + " | Potions: " + potionCount
                + " | Keys: " + keyCount + " | Steps: " + stepCount);
    }

    // Does: prints the fight status line (monster HP, player HP, potions).
    // Written by: Rin Vattanak
    static void printFightStatus(int monsterType, int monsterHp) {
        System.out.println(monsterNames[monsterType] + " HP: " + monsterHp
                + "  |  Your HP: " + playerHp + "  |  Potions: " + potionCount);
    }

    // Does: shows the final map, then prints the win / death / quit message with the step count.
    // Written by: Rin Vattanak
    static void printEnding() {
        printMap();
        System.out.println();
        if (hasWon) {
            System.out.println("YOU ESCAPED THE DUNGEON in " + stepCount + " steps!");
        } else if (playerHp <= 0) {
            System.out.println("You have fallen... GAME OVER.");
        } else {
            System.out.println("You left the dungeon. Goodbye!");
        }
    }

    // Does: program entry. Builds the map, shows the intro, runs the game, shows the result.
    // Written by: Sear Kimsan
    public static void main(String[] args) {
        createMap();
        findPlayerStart();
        printIntro();
        playGame();
        printEnding();
    }

    // Does: main game loop - draw, ask for input, act - until win, death or quit.
    // Written by: Sear Kimsan
    static void playGame() {
        while (!hasWon && !hasQuit && playerHp > 0) {
            printMap();
            printStatus();
            char choice = readValidChoice("Move (W/A/S/D), H = potion, Q = quit: ", "wasdhq");
            handleChoice(choice);
        }
    }

    // Does: runs one fight against a random monster type. Returns true if the monster
    //       is beaten, false if the player ran away or died.
    // Written by: Sear Kimsan
    static boolean fightMonster() {
        int monsterType = randomInRange(0, monsterNames.length - 1);
        int monsterHp = monsterStartHp[monsterType];
        System.out.println();
        System.out.println("*** A " + monsterNames[monsterType] + " attacks! ***");
        while (monsterHp > 0 && playerHp > 0) {
            printFightStatus(monsterType, monsterHp);
            char choice = readValidChoice("[F]ight, [H] potion or [R]un? ", "fhr");
            if (choice == 'r') {
                System.out.println("You run away!");
                monsterAttacks(monsterType);
                return false;
            }
            if (choice == 'f') {
                monsterHp -= playerAttacks(monsterType);
            } else if (!drinkPotion()) {
                continue;                      // no potion / full HP: no turn used
            }
            if (monsterHp > 0) {
                monsterAttacks(monsterType);
            }
        }
        if (playerHp > 0) {
            System.out.println("You defeated the " + monsterNames[monsterType] + "!");
        }
        return playerHp > 0;
    }

    // Does: the player hits the monster for random damage and returns that damage.
    // Written by: Sear Kimsan
    static int playerAttacks(int monsterType) {
        int damage = randomInRange(PLAYER_MIN_DAMAGE, PLAYER_MAX_DAMAGE);
        System.out.println("You hit the " + monsterNames[monsterType] + " for " + damage + ".");
        return damage;
    }

    // Does: the monster of the given type attacks the player for random damage.
    // Written by: Sear Kimsan
    static void monsterAttacks(int monsterType) {
        int damage = randomInRange(1, monsterMaxDamage[monsterType]);
        playerHp -= damage;
        System.out.println("The " + monsterNames[monsterType] + " hits you for " + damage + ".");
    }
    // Does: reads one line and only accepts a single letter that is in 'validLetters'.
    //       Empty lines, words and wrong letters just ask again - it cannot crash.
    // Written by: Kong Vanndethhanarath
    static char readValidChoice(String prompt, String validLetters) {
        while (true) {
            System.out.print(prompt);
            if (!input.hasNextLine()) {
                System.exit(0);               // input closed - stop cleanly
            }
            String line = input.nextLine().trim().toLowerCase();
            if (line.length() == 1 && validLetters.indexOf(line.charAt(0)) >= 0) {
                return line.charAt(0);
            }
            System.out.println("Please type one of: " + validLetters.toUpperCase());
        }
    }

    // Does: turns a menu letter into an action (quit, potion, or a move direction).
    // Written by: Kong Vanndethhanarath
    static void handleChoice(char choice) {
        int rowChange = 0;
        int colChange = 0;
        if (choice == 'q') {
            hasQuit = true;
            return;
        }
        if (choice == 'h') {
            drinkPotion();
            return;
        }
        if (choice == 'w') rowChange = -1;
        if (choice == 's') rowChange = 1;
        if (choice == 'a') colChange = -1;
        if (choice == 'd') colChange = 1;
        movePlayer(rowChange, colChange);
    }
    // Does: returns true if the row and column are inside the map array (prevents index errors).
    // Written by: Kong Vanndethhanarath
    static boolean isInsideMap(int row, int col) {
        return row >= 0 && row < map.length && col >= 0 && col < map[row].length;
    }

    // Does: drinks a potion (+10 HP, never above max). Returns false (and keeps the potion)
    //       if you have none or your HP is already full.
    // Written by: Kong Vanndethhanarath
    static boolean drinkPotion() {
        if (potionCount == 0) {
            System.out.println("You have no potions!");
            return false;
        }
        if (playerHp == MAX_PLAYER_HP) {
            System.out.println("Your HP is already full - the potion is saved.");
            return false;
        }
        potionCount--;
        playerHp = Math.min(MAX_PLAYER_HP, playerHp + POTION_HEAL);
        System.out.println("You drink a potion. HP is now " + playerHp + ".");
        return true;
    }

    // Does: returns a random whole number from min to max, both included.
    // Written by: Kong Vanndethhanarath
    static int randomInRange(int min, int max) {
        return min + (int) (Math.random() * (max - min + 1));
    }

}

