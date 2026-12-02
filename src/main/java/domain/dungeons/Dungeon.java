package domain.dungeons;

import utils.Direction;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

public class Dungeon {
    public static final String DEFAULT_DUNGEON_NAME = "Unknown dungeon";
    public static final int MINIMUM_DUNGEON_SIZE = 5;
    public static final int MAXIMUM_DUNGEON_SIZE = 30;
    public static final int DEFAULT_DUNGEON_SIZE = 10;
    public static final int MINIMUM_EXIT_DISTANCE_FROM_START = 2;
    private static final SecureRandom seed = new SecureRandom();

    private Room[][] rooms;
    private int dungeonSize;

    private String dungeonName;

    public Dungeon(String dungeonName, int dungeonSizeLowerOffset, int dungeonSizeUpperOffset, long customSeed) {
        setDungeonName(dungeonName);
        setSeed(customSeed);
        setDungeonSize(dungeonSizeLowerOffset, dungeonSizeUpperOffset);
        generateDungeon();
    }

    private void generateDungeon() {
        int horizontalExitPosition = setExitDistance();
        int verticalExitPosition = setExitDistance();
        createInitialDungeonLayout(horizontalExitPosition, verticalExitPosition);
        ensurePathToExit();
        openPathways();
    }

    private void ensurePathToExit() {
        Direction[] directions = Direction.values();
        List<Room> pathway = new ArrayList<>();
        int currentX = 0;
        int currentY = 0;
        pathway.add(rooms[0][0]);

        do {
            Room current = pathway.getLast();
            Direction direction = directions[seed.nextInt(0, 4)];
            switch (direction) {
                case Direction.NORTH: {
                    if (currentY == 0) break;
                    currentY--;
                    if (current.hasTopExit()) break;
                    current.toggleTopExit();
                    break;
                }
                case Direction.EAST: {
                    if (currentX == dungeonSize - 1) break;
                    currentX++;
                    if (current.hasRightExit()) break;
                    current.toggleRightExit();
                    break;
                }
                case Direction.SOUTH: {
                    if (currentY == dungeonSize - 1) break;
                    currentY++;
                    if (current.hasBottomExit()) break;
                    current.toggleBottomExit();
                    break;
                }
                case Direction.WEST: {
                    if (currentX == 0) break;
                    currentX--;
                    if (current.hasLeftExit()) break;
                    current.toggleLeftExit();
                    break;
                }
            }
        } while (!rooms[currentX][currentY].hasDungeonExit());
    }

    private int setExitDistance() {
        return seed.nextInt(MINIMUM_EXIT_DISTANCE_FROM_START, dungeonSize);
    }

    /**
     * Creates the initial layout of the dungeons based on the static {@code seed}
     *
     */
    private void createInitialDungeonLayout(int hExitPos, int vExitPos) {
        rooms = new Room[dungeonSize][dungeonSize];
        for (int row = 0; row < rooms.length; row++) {
            for (int col = 0; col < rooms[row].length; col++) {
                Room cr = new Room(seed);
                rooms[row][col] = cr;
                if (col == 0 && cr.hasLeftExit()) cr.toggleLeftExit();
                if (col == rooms[row].length - 1 && cr.hasRightExit()) cr.toggleRightExit();
                if (row == 0 && cr.hasTopExit()) cr.toggleTopExit();
                if (row == rooms.length - 1 && cr.hasBottomExit()) cr.toggleBottomExit();

                if (row == hExitPos && col == vExitPos) cr.setHasDungeonExit();
            }
        }
    }

    /**
     * Opens the pathways in surrounding {@link Room} objects within this dungeon
     */
    private void openPathways() {
        for (int row = 0; row < rooms.length; row++) {
            for (int col = 0; col < rooms[row].length; col++) {
                if (row != 0 && rooms[row][col].hasTopExit()) {
                    if (!rooms[row - 1][col].hasBottomExit()) rooms[row - 1][col].toggleBottomExit();
                }
                if (col != 0 && rooms[row][col].hasLeftExit()) {
                    if (!rooms[row][col - 1].hasBottomExit()) rooms[row][col - 1].toggleRightExit();
                }
                if (row != rooms.length - 1 && rooms[row][col].hasBottomExit()) {
                    if (!rooms[row + 1][col].hasTopExit()) rooms[row - 1][col].toggleTopExit();
                }
                if (col != rooms[row].length - 1 && rooms[row][col].hasRightExit()) {
                    if (!rooms[row][col + 1].hasLeftExit()) rooms[row][col + 1].toggleLeftExit();
                }
            }
        }
    }

    /**
     * Sets the dungeonName
     *
     * @param dungeonName The name given to the dungeon instance
     */
    private void setDungeonName(String dungeonName) {
        if (dungeonName != null && !dungeonName.isBlank()) {
            this.dungeonName = dungeonName;
            return;
        }
        this.dungeonName = DEFAULT_DUNGEON_NAME;
    }

    private void setSeed(long customSeed) {
        if (customSeed == 0) return;
        seed.setSeed(customSeed);
    }

    /**
     * Sets the size of the dungeon between a {@code floor} and a {@code roof} value
     *
     * @param floor Minimum amount of {@link Room}s
     *              for each row in the {@code dungeon}, defaults to {@link MINIMUM_DUNGEON_SIZE} if 0 or lower
     * @param roof  Maximum amount of {@link Room}s
     *              for each row in the {@code dungeon}, defaults to {@link MINIMUM_DUNGEON_SIZE} if 0 or lower
     */
    private void setDungeonSize(int floor, int roof) {
        if (floor <= 0 && roof <= 0) {
            this.dungeonSize = DEFAULT_DUNGEON_SIZE;
            return;
        }
        floor = Math.max(floor, 0);
        roof = Math.max(roof, 0);
        int proposedSize = DEFAULT_DUNGEON_SIZE + seed.nextInt((floor * -1), roof + 1);
        this.dungeonSize = Math.clamp(proposedSize, MINIMUM_DUNGEON_SIZE, MAXIMUM_DUNGEON_SIZE);
    }

    public int getDungeonSize() {
        return this.dungeonSize;
    }

    public String getDungeonName() {
        return dungeonName;
    }

    public Room getRoom(int horizontalPosition, int verticalPosition) {
        return rooms[horizontalPosition][verticalPosition];
    }
}
