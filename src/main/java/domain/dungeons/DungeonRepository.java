package domain.dungeons;

import persistence.DungeonMapper;

import java.util.List;
import java.util.Objects;

public class DungeonRepository {
    private final DungeonMapper mapper;
    private final List<Dungeon> dungeons;

    DungeonRepository() {
        mapper = new DungeonMapper();
        dungeons = mapper.getDungeons();
    }

    public void add(Dungeon dungeon) {
        for (Dungeon d : dungeons) {
            if (Objects.equals(d.getDungeonName(), dungeon.getDungeonName())) {
                throw new IllegalArgumentException("Dungeon name already exists");
            }
        }
        dungeons.add(dungeon);
    }

    public Dungeon getDungeon(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("dungeonName is empty");
        for (Dungeon dungeon : dungeons) {
            if (Objects.equals(dungeon.getDungeonName(), name)) return dungeon;
        }
        return null;
    }

    public int getUnconqueredCount() {
        int total = 0;
        for (Dungeon dungeon : dungeons) {
            if (!dungeon.isCompleted()) total++;
        }
        return total;
    }

    public List<Dungeon> getDungeons() {
        return dungeons;
    }

    public Dungeon getUnconqueredDungeon() {
        for (Dungeon dungeon : dungeons) {
            if (!dungeon.isCompleted()) return dungeon;
        }
        return null;
    }
}
