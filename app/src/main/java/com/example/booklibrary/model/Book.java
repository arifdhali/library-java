package com.example.booklibrary.model;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private String category;
    private String year;
    private int available;
    private boolean status;

    // Constructor
    public Book(int bookId, String title, String author,  boolean staus) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.status = staus;
    }
    public Book(int bookId, String title, String author, String category, String year, int available) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.year = year;
        this.available = available;
    }
    public Book(int bookId, String title, String author, String category, String year, int available,boolean status) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.year = year;
        this.available = available;
    }

    // Getters & Setters
    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public int getAvailable() {
        return available;
    }
    public boolean getStatus() {
        return status;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

}

