package domain.entities;

import domain.dungeons.Room;
import utils.Direction;

public class Player extends Entity {
    public final double DEFAULT_EXP_LEVEL_THRESHOLD = 100;
    public final double DEFAULT_EXP_LEVEL_THRESHOLD_INCREASE = 1.5;

    private double exp;
    private double expMultiplier;
    private int level = 1;
    private double expLevelThreshold = DEFAULT_EXP_LEVEL_THRESHOLD;
    private double expLevelThresholdIncrease = DEFAULT_EXP_LEVEL_THRESHOLD_INCREASE;

    private int xPos;
    private int yPos;


    public Player(String name, double statMultiplier) {
        final int DEFAULT_HEALTH = 100;
        final int DEFAULT_ARMOR = 10;
        final int DEFAULT_DAMAGE = 15;
        super(DEFAULT_HEALTH, DEFAULT_ARMOR, DEFAULT_DAMAGE, name, statMultiplier);
        setExpMultiplier(statMultiplier);
    }

    public void gainEXP(float baseAmount) {
        if (baseAmount <= 0) return;
        this.exp += (baseAmount * expMultiplier);


    }

    private boolean isLeveledUp() {
        if (this.exp < expLevelThreshold) return false;
        level++;
        expLevelThreshold *= expLevelThresholdIncrease;
        return true;
    }

    private void setExpMultiplier(double expMultiplier) {
        if (expMultiplier <= 0) return;
        this.expMultiplier = expMultiplier;
    }

    /**
     * Moves the player in one of the 4 cardinal directions to a new {@link Room}
     *
     * @param direction The cardinal direction from {@link Direction} in which to move
     */
    public void move(Direction direction, int dungeonSize) {
        switch (direction) {
            case NORTH -> {
                if (xPos == 0) {
                    throw new IllegalArgumentException("Illegal move, out of bounds");
                }
                xPos--;
            }
            case SOUTH -> {
                if (xPos == dungeonSize - 1) {
                    throw new IllegalArgumentException("Illegal move, out of bounds");
                }
                xPos++;
            }
            case EAST -> {
                if (yPos == dungeonSize - 1) {
                    throw new IllegalArgumentException("Illegal move, out of bounds");
                }
                yPos++;
            }
            case WEST -> {
                if (yPos == 0) {
                    throw new IllegalArgumentException("Illegal move, out of bounds");
                }
                yPos--;
            }
        }
    }

    public int getXPos() {
        return xPos;
    }

    public int getYPos() {
        return yPos;
    }

    public double getExp() {
        return exp;
    }

    public int getLevel() {
        return level;
    }
}