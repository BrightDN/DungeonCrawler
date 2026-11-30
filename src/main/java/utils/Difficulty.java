package utils;


public enum Difficulty {
    EASY(1.5, 0.75),
    MEDIUM(1, 1),
    HARD(0.75, 1.5);

    private final double playerStatMultiplier;
    private final double enemyStatMultiplier;

    Difficulty(double playerStatMultiplier, double enemyStatMultiplier) {
        this.playerStatMultiplier = playerStatMultiplier;
        this.enemyStatMultiplier = enemyStatMultiplier;
    }

    public static Difficulty[] getAllDifficulties() {
        return Difficulty.values();
    }

    public double getPlayerStatMultiplier() {
        return playerStatMultiplier;
    }

    public double getEnemyStatMultiplier() {
        return enemyStatMultiplier;
    }
}