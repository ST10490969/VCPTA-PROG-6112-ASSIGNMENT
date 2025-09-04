/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package series.app;

import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */

// (Farrell, 2022), (OpenAI, 2023)

public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        // Objects created to access the scanner class and methods
        Scanner scanner = new Scanner(System.in);
        Series series = new Series();

        // Declare a variable to store the menu seletion
        int choice;

        // Do while loop to repeat menu display options
        do {        
            // Display menu
            System.out.println("LATEST SERIES - 2025");
            System.out.println("******************************");
            System.out.println("Enter (1) to launch menu or any other key to exit");
            System.out.println(" ");

            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit application.");

            System.out.println("Please enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1:
                    series.CaptureSeries();
                    break;
                case 2:
                    series.SearchSeries();
                    break;
                case 3:
                    series.UpdateSeries();
                    break;
                case 4:
                    series.DeleteSeries();
                    break;
                case 5:
                    series.SeriesReport();
                    break;
                case 6:
                    series.ExitSeriesApplication();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6); // keeps showing menu until application is terminated when option 6 is selected
    } 
}

