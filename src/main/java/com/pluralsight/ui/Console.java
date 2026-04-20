package com.pluralsight.ui;
import java.util.*;
public class Console {
    static Scanner scanner = new Scanner(System.in);

    /**
     * Displays message and prompts user for an integer.
     * @param prompt the message user is shown before they enter an integer.
     * @return Integer that user enters.
     */
    public static int promptForInt(String prompt){
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine());
    }

    /**
     * Displays message and prompts user for a string.
     * @param prompt the message user is shown before they enter a string.
     * @return String that user enters.
     */
    public static String promptForString(String prompt){
        System.out.print(prompt);
        return scanner.nextLine();
    }

    /**
     * Displays error message to user.
     */
    public static void errorMessage(){
        System.out.println("Oops! Try again!");
    }


}
