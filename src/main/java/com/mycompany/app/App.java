package com.mycompany.app;

/**
 * Main application entry point.
 */
public class App {
    /**
 * Main application entry point.
    */
    public static void main(String[] args) {
        System.out.println("Hello Factorizer!");
        Factorizer.getInstance().run(args);
    }
}
