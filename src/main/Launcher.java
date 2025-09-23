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

        simpleHandler.handle("Alice", 75);
        simpleHandler.handle("Jan", 120);
        simpleHandler.handle("Bob", 250);
        simpleHandler.handle("Charlie", 4000);
    }
}
