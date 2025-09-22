package main;

import Service.*;

public class Launcher {

    public static void main(String[] args) {
        Handler simpleHandler = new SimpleHandler();
        Handler middleHandler = new MiddleHandler();
        Handler advancedHandler = new AdvancedHandler();

        simpleHandler.setNext(middleHandler);
        middleHandler.setNext((advancedHandler));

        new Klanten();

        simpleHandler.handle("Sebastiaan", 75);
        simpleHandler.handle("Michel", 120);
        simpleHandler.handle("Melissa", 250);
        simpleHandler.handle("Kim", 4000);
    }
}
