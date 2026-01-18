package com.example.using_model_mapper.demo.controller;

import com.example.using_model_mapper.demo.dto.BookRequest;
import com.example.using_model_mapper.demo.dto.BookResponse;
import com.example.using_model_mapper.demo.service.BookService;
import jakarta.persistence.GeneratedValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book-cont")
public class BookController {
    @Autowired
    private BookService bookService;
    @PostMapping("/addbooks")
    ResponseEntity<Void> addBook(@RequestBody BookRequest bookRequest){
        bookService.addBook(bookRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    @PutMapping("/updatebooks")
    ResponseEntity<Void> updateBook(@RequestBody BookRequest bookRequest){
        bookService.updateBook(bookRequest);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }
    @DeleteMapping("/deletebooks/{bookId}")
    ResponseEntity<Void> deleteBook(@PathVariable int bookId){
        bookService.deleteBook(bookId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
    @GetMapping("/getbookbyId/{bookId}")
    ResponseEntity<BookResponse> getById(@PathVariable int bookId){
        BookResponse bookResponse=bookService.getById(bookId);
        return ResponseEntity.ok(bookResponse);
    }
    @GetMapping("/getAllBooks")
    ResponseEntity<List<BookResponse>> getAllBooks(){
        List<BookResponse> books=bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }
    @GetMapping("/getBooksByAuthor/{author}")
    ResponseEntity<List<BookResponse>> getBooksByAuthor(@PathVariable String author){
        List<BookResponse> books=bookService.getByAuthor(author);
        return ResponseEntity.ok(books);
    }
}
