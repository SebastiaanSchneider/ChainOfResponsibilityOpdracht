package main;

import Service.AdvancedHandler;
import Service.MiddleHandler;
import Service.SimpleHandler;
import Service.SupportHandler;

public class Launcher {

    public static void main(String[] args) {
        SupportHandler simpleHandler = new SimpleHandler();
        SupportHandler middleHandler = new MiddleHandler();
        SupportHandler advancedHandler = new AdvancedHandler();

        simpleHandler.setNextHandler(middleHandler);
        middleHandler.setNextHandler(advancedHandler);

        simpleHandler.handleRequest("password aanpassen");
        simpleHandler.handleRequest("software bug");
        simpleHandler.handleRequest("Iets totaal anders");
    }
}
