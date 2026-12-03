package domain.dungeons;

import dto.DungeonDTO;
import utils.Difficulty;

public class DungeonController {
    private final DungeonRepository dungeonRepo;
    private Dungeon currentDungeon;

    public DungeonController() {
        dungeonRepo = new DungeonRepository();
    }

    public void createDungeon(String name, int floorSizeOffset, int roofSizeOffset) {
        Dungeon dungeon = new Dungeon(name, floorSizeOffset, roofSizeOffset);
        dungeonRepo.add(dungeon);
    }

    public void enterDungeon(String name) {
        this.currentDungeon = dungeonRepo.getDungeon(name);
    }

    public boolean hasRoomLoot(int hPos, int vPos) {
        return this.currentDungeon.getRoom(hPos, vPos).hasLoot();
    }

    public DungeonDTO getCurrentDungeon() {
        return new DungeonDTO(
                this.currentDungeon.getDungeonName()
        );
    }

    public int getCurrentDungeonSize() {
        return this.currentDungeon.getDungeonSize();
    }

    public void initializeDungeons(Difficulty difficulty) {

    }

    public int getUnconqueredDungeonsCount() {
        return dungeonRepo.getUnconqueredCount();
    }
}
