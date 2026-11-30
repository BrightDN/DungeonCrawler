package domain;

import domain.dungeons.DungeonController;
import domain.entities.EntityController;
import utils.Difficulty;
import utils.Direction;

public class GameController {
    private Difficulty difficulty = Difficulty.MEDIUM;
    private boolean gameRunning;
    private final DungeonController dc;
    private final EntityController ec;
    // TODO : Add remaining controllers to the GameController
    //  -> CUI | GUI will only communicate with the GameController

    public GameController() {
        this.dc = new DungeonController();
        this.ec = new EntityController();
    }

    public void movePlayer(Direction direction) {
        ec.movePlayer(direction, dc.getCurrentDungeonSize());
    }

    public void createPlayer(String name) {
        ec.createPlayer(Difficulty.MEDIUM, name);
    }

//    public void createEnemy(String name, Double expYield, int health) {
//        ec.createEnemy(Difficulty.MEDIUM, name, expYield, health);
//    }

    public void startGame() {
        gameRunning = true;
    }

    public boolean isGameRunning() {
        return gameRunning;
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
}
