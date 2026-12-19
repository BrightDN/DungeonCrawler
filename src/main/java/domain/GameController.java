package domain;

import domain.dungeons.Dungeon;
import domain.dungeons.DungeonController;
import domain.entities.EntityController;
import dto.DungeonDTO;
import utils.Difficulty;
import utils.Direction;

public class GameController {
    private Difficulty difficulty = Difficulty.MEDIUM;
    private final DungeonController dc;
    private final EntityController ec;

    private boolean isGameRunning;

    public boolean isGameRunning() {
        return isGameRunning;
    }

    public GameController() {
        this.dc = new DungeonController();
        this.ec = new EntityController();
    }

    // Player methods
    public void movePlayer(Direction direction) {
        ec.movePlayer(direction, dc.getCurrentDungeonSize());
    }

    public void createPlayer(String name) {
        ec.createPlayer(difficulty, name);
    }

    public boolean isPlayerAlive() {
        return ec.isPlayerAlive();
    }

    public int getPlayerXCoordinate() {
        return ec.getPlayerXCoordinate();
    }

    public int getPlayerYCoordinate() {
        return ec.getPlayerYCoordinate();
    }

//    public void createEnemy(String name, Double expYield, int health) {
//        ec.createEnemy(Difficulty.MEDIUM, name, expYield, health);
//    }

    public void initializeGame() {
        dc.initializeDungeons(difficulty);
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public Difficulty[] getAllDifficulty() {
        return Difficulty.getAllDifficulties();
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    // Dungeon methods
    public int getUnconqueredDungeonsCount() {
        return dc.getUnconqueredDungeonsCount();
    }

    public DungeonDTO getUnconqueredDungeon() {
        Dungeon dungeon = dc.getUnconqueredDungeon();
        return new DungeonDTO(
                dungeon.getDungeonName(),
                dungeon.getDungeonSize()
        );
    }
}
