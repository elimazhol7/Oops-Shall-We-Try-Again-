package org.example;

import java.util.Scanner;

public class App {
  public int getInput(int lower,  int upper, String prompt, String errorMessage) {
   Scanner scanner = new Scanner(System.in);
        int value;

        while (true) {
            System.out.println(prompt);

            // checking if input is an integer
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();

                // checking bounds
                if (value >= lower && value <= upper) {
                    return value; // valid input, return it
                } else {
                    System.out.println(errorMessage);
                }
            } else {
                // lets handle invalid input (not an integer)
                System.out.println(errorMessage);
                scanner.next(); // clear invalid input
            }
        }
    }

  public static void main(String[] args) {
    App app = new App();
    int result = app.getInput(-100, 100, "Enter a number between -100 and 100:", "Invalid input. Please try again.");
    System.out.println("You entered: " + result);
        }
    }
