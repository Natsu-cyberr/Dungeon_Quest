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

}

