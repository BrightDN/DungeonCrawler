package persistence;

import dto.DungeonDTO;

import java.util.ArrayList;
import java.util.List;

public class DungeonMapper {

    // TODO: SQL DATABANK

    // PRETEND DATABANK STRUCTURE: dungeon(name, size)
    public List<DungeonDTO> getDungeons() {
        List<DungeonDTO> dungeons = new ArrayList<>();
        DungeonDTO d = new DungeonDTO("Haunted graveyard", 5);
        dungeons.add(d);
        d = new DungeonDTO("Frosted caverns", 9);
        dungeons.add(d);
        d = new DungeonDTO("Dark forest", 9);
        dungeons.add(d);
        d = new DungeonDTO("Hellfire", 12);
        dungeons.add(d);
        return dungeons;
    }

    public void addDungeon(DungeonDTO dto) {
        throw new UnsupportedOperationException();
    }
}
