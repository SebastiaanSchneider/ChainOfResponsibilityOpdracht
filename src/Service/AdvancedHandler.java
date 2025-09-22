package Service;

import java.util.Map;

public class AdvancedHandler extends SupportHandler {
    private final Map<String, Integer> peopleMap = new Klanten().getPeopleMap();
    private final int MAX_APPROVAL = 10000;

    @Override
    public void handle(String name, int amount){
        if(peopleMap.containsKey(name)) {
            if (amount <= MAX_APPROVAL) {
                System.out.println("Baas: Ik ga het voor je oppakken!");
                if (amount <= peopleMap.get(name)) {
                    System.out.println("De aanvraag is goedgekeurd!\n");
                } else {
                    System.out.println("De aanvraag is afgekeurd.\n");
                }
            } else {
                if (handler != null) {
                    System.out.println("Baas: Dit is te veel geld voor ons!\n");
                    handler.handle(name, amount);
                }
            }
        } else {
            System.out.println("Persoon niet gevonden.\n");
        }
    }
}
