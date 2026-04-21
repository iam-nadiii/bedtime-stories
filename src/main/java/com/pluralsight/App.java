package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class App {


    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        char isRunning = 'y';

        do {

            System.out.print("=== Menu ===\n" +
                    "1. Goldilocks and the Three Bears\n" +
                    "2. Employees List\n" +
                    "3. Hansel and Gretel\n" +
                    "4. Inventory\n" +
                    "5. Mary had a little lamb\n" +
                    "Enter a number to choose from the list above: ");


            int userChoice = scanner.nextInt();
            System.out.println();
            String fileName = "";

            switch (userChoice) {
                case 1 -> fileName = "goldilocks.txt";
                case 2 -> fileName = "employees.csv";
                case 3 -> fileName = "hansel_and_gretel.txt";
                case 4 -> fileName = "inventory.csv";
                case 5 -> fileName = "mary_had_a_little_lamb.txt";
                default -> System.out.println("Error! Please enter a number between 1 and 5");
            }
            String input;

            try {
                FileReader fileReader = new FileReader(fileName);

                BufferedReader bufReader = new BufferedReader(fileReader);
                while ((input = bufReader.readLine()) != null) {
                    System.out.println(input);
                }
                bufReader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }

            System.out.print("Do you want to run this again? (y/n) ");
            isRunning = scanner.next().charAt(0);

        } while(isRunning == 'y');


    }
}

//In this exercise you will practice using a Scanner object to load and read a text file in
//your java application.
//        EXERCISE 2
//Create a new Java application names bedtime-stories.
//        Remember: When creating a new Java project, create a new git repository and commit
//your changes often! Don’t forget to push to github.com. Always share your IntelliJ
//project to GitHub!
//Unzip the DataFiles.zip file and copy the three children's stories to your
//BedtimeStories project folder. (goldilocks.txt, hansel_and_gretel.txt
//and mary_had_a_little_lamb.txt).
//Each story text file contains a children’s bedtime story.
//For example:
//Goldilocks.txt
//Goldilocks and the Three Bears
//Once upon a time a girl named Goldilocks lived in
//a house at the edge of the woods. In those days
//curls of hair were called "locks." She was
//"Goldilocks" because golden hair ran down her head
//and shoulders.

//Prompt the user for the name of the story/file to read.
//Use a new BufferedReader to load and read each line of the selected story in the
//file. Print the file to the screen, but add a line number to the beginning of each line

