package Service;

import java.util.HashMap;
import java.util.Map;

public class Klanten {

    private final Map<String, Integer> peopleMap;

    public Klanten() {
        peopleMap = new HashMap<>();
        peopleMap.put("Sebastiaan", 60);
        peopleMap.put("Melissa", 650);
        peopleMap.put("Kim", 3500);
    }

    public Map<String, Integer> getPeopleMap() {
        return peopleMap;
    }

    public void printMap() {
        peopleMap.forEach((name, value) -> System.out.println(name + ": " + value));
    }
}
