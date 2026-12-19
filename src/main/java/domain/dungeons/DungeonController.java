package domain.dungeons;

import utils.Difficulty;

public class DungeonController {
    private final DungeonRepository dungeonRepo;
    private Dungeon currentDungeon;

    public DungeonController() {
        dungeonRepo = new DungeonRepository();
    }

    public void createDungeon(String name, int size) {
        dungeonRepo.add(name, size);
    } // THIS WILL ONLY BE USED BY ADMINS, THIS WILL BE IN V3, V1 = CUI, V2 = CUI+GUI, V3 = CUI+GUI+ADMIN

    public void enterDungeon(String name) {
        this.currentDungeon = dungeonRepo.getDungeon(name);
    }

    public boolean hasRoomLoot(int hPos, int vPos) {
        return this.currentDungeon.getRoom(hPos, vPos).hasLoot();
    }

    public Dungeon getCurrentDungeon() {
        return currentDungeon;
    }

    public int getCurrentDungeonSize() {
        return this.currentDungeon.getDungeonSize();
    }

    public void initializeDungeons(Difficulty difficulty) {
        dungeonRepo.loadDungeons();
    }

    public int getUnconqueredDungeonsCount() {
        return dungeonRepo.getUnconqueredCount();
    }

    public Dungeon getUnconqueredDungeon() {
        return dungeonRepo.getUnconqueredDungeon();
    }
}
