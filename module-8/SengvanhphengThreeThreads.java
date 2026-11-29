/*
 * Name: Eric Sengvanhpheng
 * Date: November 2026
 * Course: CSD 420 - Advanced Java
 * Assignment: Module 8 - Three Threads
 * Purpose: Uses three concurrent threads to generate and display 10,000 random 
 * letters, digits, and symbols in real time within a JavaFX TextArea.
 */

// package com.example.csd420mod8;

import java.util.Random;
import javafx.application.Platform;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * Displays interleaved output from three separate threads generating random
 * letters, digits, and special characters.
 */
public class SengvanhphengThreeThreads extends Application {

    /** Shared Random instance for generating character indices. */
    private static final Random rand = new Random();

    /**
     * Initializes the JavaFX UI, runs validation tests, and starts the three
     * character-generating threads.
     *
     * @param primaryStage the primary window stage for this application
     */
    @Override
    public void start(Stage primaryStage) {
        // Verify helper methods before launching UI threads
        runTests();

        // Set up a text-wrapping TextArea inside the main scene
        TextArea textArea = new TextArea();
        textArea.setWrapText(true);

        Scene scene = new Scene(new StackPane(textArea), 500, 350);
        primaryStage.setTitle("Three Threads Output");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Thread 1: Generates 10,000 random lowercase letters
        Runnable printLetters = () -> {
            for (int i = 0; i < 10000; i++) {
                char letter = getRandomLetter();
                // Queue UI updates on the JavaFX Application Thread to prevent concurrency errors
                Platform.runLater(() -> textArea.appendText(String.valueOf(letter)));
            }
        };
        Thread letterThread = new Thread(printLetters);

        letterThread.start();

        // Thread 2: Generates 10,000 random digits (0-9)
        Runnable printDigits = () -> {
            for (int i = 0; i < 10000; i++) {
                char digit = getRandomDigit();
                Platform.runLater(() -> textArea.appendText(String.valueOf(digit)));
            }
        };
        Thread digitThread = new Thread(printDigits);

        digitThread.start();
        
        // Thread 3: Generates 10,000 random special symbols
        Runnable printSymbols = () -> {
            for (int i = 0; i < 10000; i++) {
                char symbol = getRandomSymbol();
                Platform.runLater(() -> textArea.appendText(String.valueOf(symbol)));
            }
        };
        Thread symbolThread = new Thread(printSymbols);

        symbolThread.start();
    }

    /**
     * Generates a random lowercase letter from 'a' to 'z'.
     *
     * @return a random lowercase char
     */
    public static char getRandomLetter() {
        return (char) ('a' + rand.nextInt(26)); 
    }

    /**
    * Generates a random numeric digit from '0' to '9'.
    *
    * @return a random digit char
    */
    public static char getRandomDigit() {
        return (char) ('0' + rand.nextInt(10)); 
    }

    /**
    * Selects a random symbol from the set (!, @, #, $, %, &, *).
    *
    * @return a random symbol char
    */
    public static char getRandomSymbol() {
        String symbols = "!@#$%&*";
        return symbols.charAt(rand.nextInt(symbols.length())); 
    }

    /**
     * Runs 1,000 iterations of each character generator to verify valid output
     * ranges before starting the threads.
     */
    public static void runTests() {
        for (int i = 0; i < 1000; i++) {
            char letter = getRandomLetter();
            if (!Character.isLowerCase(letter)) {
                throw new AssertionError("Invalid letter: " + letter);
            }
            char digit = getRandomDigit();
            if (!Character.isDigit(digit)) {
                throw new AssertionError("Invalid digit: " + digit);
            }
            char symbol = getRandomSymbol();
            if ("!@#$%&*".indexOf(symbol) == -1) {
                throw new AssertionError("Invalid symbol: " + symbol);
            }
        }
        System.out.println("All method tests passed");
    }

    /**
     * Main entry point to launch the JavaFX application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}