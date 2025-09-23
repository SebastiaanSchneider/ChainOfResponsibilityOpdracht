package Service;

import java.util.HashMap;
import java.util.Map;

public class Klanten {

    private final Map<String, Integer> peopleMap;

    public Klanten() {
        peopleMap = new HashMap<>();
        peopleMap.put("Alice", 60);
        peopleMap.put("Bob", 650);
        peopleMap.put("Charlie", 3500);
    }

    public Map<String, Integer> getPeopleMap() {
        return peopleMap;
    }
}
