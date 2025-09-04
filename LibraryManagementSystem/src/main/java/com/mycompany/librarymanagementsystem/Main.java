package com.mycompany.librarymanagementsystem;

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
        BookModel book = new Book();

        // Declare a variable to store the menu seletion
        int choice;

        // Do while loop to repeat menu display options
        do {        
            // Display menu
            System.out.println("LIBRARY MANAGEMENT SYSTEM");
            System.out.println("");
            System.out.println("Enter (1) to launch menu or any other key to exit");
            System.out.println(" ");

            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new book.");
            System.out.println("(2) Search for a book.");
            System.out.println("(3) Update book.");
            System.out.println("(4) Delete a book.");
            System.out.println("(5) View book report.");
            System.out.println("(6) Exit application.");

            System.out.println("Please enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1:
                    book.CaptureBook();
                    break;
                case 2:
                    book.SearchBook();
                    break;
                case 3:
                    book.UpdateBook();
                    break;
                case 4:
                    book.DeleteBook();
                    break;
                case 5:
                    book.BookReport();
                    break;
                case 6:
                    book.ExitBookApplication();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6); // keeps showing menu until application is terminated when option 6 is selected
    } 
}