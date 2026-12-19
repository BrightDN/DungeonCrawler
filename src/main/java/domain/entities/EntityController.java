package domain.entities;

import dto.PlayerDTO;
import utils.Difficulty;
import utils.Direction;

public class EntityController {
    private Player player;
    private final EnemyRepository enemyRepository;

    public EntityController() {
        this.enemyRepository = new EnemyRepository();
    }

    public void createPlayer(Difficulty difficulty, String name) {
        if (player != null) throw new IllegalArgumentException("A player already exists");
        this.player = new Player(name, difficulty.getPlayerStatMultiplier());
    }

//    public void createEnemy(Difficulty difficulty, String name, Double expYield, int health) {
//        Enemy newEnemy = new Enemy(difficulty, name, expYield, health);
//        enemyRepository.createEnemy(newEnemy);
//    }

    public void movePlayer(Direction direction, int dungeonSize) {
        player.move(direction, dungeonSize);
    }

    public PlayerDTO getPlayer() {
        return new PlayerDTO(
                this.player.getName()
        );
    }

    public Enemy getEnemy(String name) {
        return enemyRepository.getEnemy(name);
    }

    public boolean isPlayerAlive() {
        return player.isAlive();
    }

    public int getPlayerXCoordinate() {
        return player.getXPos();
    }

    public int getPlayerYCoordinate() {
        return player.getYPos();
    }
}
