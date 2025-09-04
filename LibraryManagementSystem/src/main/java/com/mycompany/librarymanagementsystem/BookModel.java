package com.mycompany.librarymanagementsystem;

/**
 *
 * @author lab_services_student
 */
public class BookModel {
    private String bookID;
    private String bookName;
    private String author;
    private String genre;

    public BookModel(String bookID, String bookName, String author, String genre) {
        this.bookID = bookID;
        this.bookName = bookName;
        this.author = author;
        this.genre = genre;
    }

    public String getBookID() {
        return bookID;
    }

    public void setBookID(String bookID) {
        this.bookID = bookID;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    } 
}
