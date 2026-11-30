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

}
