package domain.dungeons;

import dto.DungeonDTO;
import persistence.DungeonMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DungeonRepository {
    private final DungeonMapper mapper;
    private final List<Dungeon> dungeons = new ArrayList<>();

    DungeonRepository() {
        mapper = new DungeonMapper();
    }

    private void loadDungeons() {
        List<DungeonDTO> dtos = mapper.getDungeons();
        for (DungeonDTO dto : dtos) {
            dungeons.add(new Dungeon(dto.name(), 2, 2));
        }
    }

    public void add(String name, int size) {
        for (Dungeon d : dungeons) {
            if (Objects.equals(d.getDungeonName(), name)) {
                throw new IllegalArgumentException("Dungeon name already exists");
            }
        }
        mapper.addDungeon(new DungeonDTO(name, size));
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
