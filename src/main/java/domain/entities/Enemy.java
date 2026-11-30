package domain.entities;

abstract class Enemy extends Entity {
    private double expYield;

    public Enemy(String name, double expYield, int health, int armor, int damage, double statMultiplier) {
        super(health, armor, damage, name, statMultiplier);
        setExpYield(expYield);
    }

    private void setExpYield(double expYield) {
        if (expYield < 0) {
            throw new IllegalArgumentException("Negative EXP YIELD");
        }
        this.expYield = expYield;
    }

    public double getExpYield() {
        return expYield;
    }
}
