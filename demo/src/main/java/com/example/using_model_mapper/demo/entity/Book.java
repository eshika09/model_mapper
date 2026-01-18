package com.example.using_model_mapper.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name="books")
public class Book {
    private String title;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int bookId;
    private String author;
    private double price;
    private String isbn;

    public Book(String title, int bookId, String author, double price, String isbn) {
        this.title = title;
        this.bookId = bookId;
        this.author = author;
        this.price = price;
        this.isbn = isbn;
    }
    public Book(){}

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
