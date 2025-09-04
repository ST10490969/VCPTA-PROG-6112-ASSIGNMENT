package com.mycompany.librarymanagementsystem;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
// (Farrell, 2022), (OpenAI, 2023)

public class Book {
    Scanner scanner = new Scanner(System.in);
    
    BookModel[] bookArray = new BookModel[30];
    int bookCount = 0;


    public void CaptureBook() {
        if (bookCount >= bookArray.length){
            System.out.println("The shelf is full. New books cannot be added.");
            return;
        }
      
        System.out.println("Please enter the book's ID:");
        String bookID = scanner.nextLine();
        
        System.out.println("Please enter the book's genre:");
        String bookGenre = scanner.nextLine();
        
        System.out.println("Please enter the book's name:");
        String bookName = scanner.nextLine();
        
        System.out.println("Please enter the book's author:");
        String bookAuthor = scanner.nextLine();
      
        //Creating a book and storing into an array
        BookModel newBook = new BookModel (bookID, bookGenre, bookName, bookAuthor);
        bookArray[bookCount] = newBook;
        bookCount++;
      
        System.out.println("The book has been successfully added to the shelf.");
    }
    
    public String SearchBook(String author,String title) {
        
        System.out.println("Please enter the book's ID to search.");
        String searchId = scanner.nextLine(); 
        boolean found = false;
    
        for (int i = 0; i < bookCount; i++){
            if (bookArray[i].getBookID().equalsIgnoreCase(searchId)){
                System.out.println("Book found");
                System.out.println("Book ID: " + bookArray[i].getBookID());
                System.out.println("Book Genre: " + bookArray[i].getAuthor());
                System.out.println("Book Name: " + bookArray[i].getBookName());
                System.out.println("Book Author: " + bookArray[i].getAuthor());
                found = true;
                break;
            }
        }
 
        if (found == false) {
            System.out.println("The book was not found.");
        }
    }
    
    public void UpdateBook() {
        System.out.println("Please enter the series ID to update: ");
        String updateId = scanner.nextLine();
        boolean found = false;
        
        for (int i = 0; i < bookCount; i++){
            if (bookArray[i].getBookID().equalsIgnoreCase(updateId)){
                System.out.println("Please enter the new book name:");
                String newName = scanner.nextLine();
                bookArray[i].setBookName(newName);
                System.out.println("The book's name has been successfully updated");
                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("The book was not found.");
        }
    }
    
    public void DeleteBook() {
        System.out.println("Please enter the book ID belonging to the book you would like to delete:");
        String deleteId = scanner.nextLine();
        boolean found = false;
        
        for (int i = 0; i < bookCount; i++) {
            if (bookArray[i].getBookID().equalsIgnoreCase(deleteId)) {
                for (int j = i; j < bookCount - 1; j++) {
                    bookArray[j] = bookArray[j + 1];
                }
                bookArray[bookCount - 1] = null;
                bookCount--;
                System.out.println("The book was successfully deleted.");
                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("The book was not found.");
        }
    }
    
    public void SeriesReport(){         
        if (bookCount == 0){
            System.out.println("There are no books on the shelf at present.");
            return;
        }

        System.out.println("Book Report:");
        for (int i = 0; i < bookCount; i++){
            System.out.println("-------------------------------------------------" +
                "\n Book ID: " + bookArray[i].getBookID() +
                "\n Book Genre: " + bookArray[i].getGenre() +
                "\n Book Name: " + bookArray[i].getBookName() +
                "\n Book Author: " + bookArray[i].getAuthor() +
                "\n -------------------------------------------------");
        }
    }
   
    // Method to exit the application            
    public void ExitBookApplication(){         
        System.out.println("Thank you for visiting the Library Management System Application. Goodbye!");
    }
}
