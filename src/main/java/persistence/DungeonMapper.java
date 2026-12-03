package persistence;

import domain.dungeons.Dungeon;

import java.util.ArrayList;
import java.util.List;

public class DungeonMapper {

    // TODO: SQL DATABANK
    public List<Dungeon> getDungeons() {
        List<Dungeon> dungeons = new ArrayList<>();
        Dungeon d = new Dungeon("Haunted graveyard", 0, 2);
        dungeons.add(d);
        return dungeons;
    }
}
