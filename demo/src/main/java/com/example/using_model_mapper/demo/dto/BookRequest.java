package com.example.using_model_mapper.demo.dto;

public class BookRequest {
    private int bookId;
    private String title;
    private String author;
    private double price;


    public BookRequest(String title, String author, double price, int bookId) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.bookId=bookId;
    }
    public BookRequest(){}

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getBookId(){
        return bookId;
    }

    public void setBookId(int bookId){
        this.bookId=bookId;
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
}
