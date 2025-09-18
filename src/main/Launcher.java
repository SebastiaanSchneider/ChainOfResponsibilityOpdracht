package main;

import Service.*;

public class Launcher {

    public static void main(String[] args) {
        Handler simpleHandler = new SimpleHandler();
        Handler middleHandler = new MiddleHandler();
        Handler advancedHandler = new AdvancedHandler();

        simpleHandler.setNext(middleHandler);
        middleHandler.setNext((advancedHandler));

        simpleHandler.handle("password aanpassen");
        simpleHandler.handle("software bug");
        simpleHandler.handle("Iets totaal anders");
    }
}
