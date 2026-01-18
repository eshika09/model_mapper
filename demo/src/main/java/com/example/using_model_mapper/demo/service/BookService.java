package com.example.using_model_mapper.demo.service;

import com.example.using_model_mapper.demo.dto.BookRequest;
import com.example.using_model_mapper.demo.dto.BookResponse;
import com.example.using_model_mapper.demo.entity.Book;
import com.example.using_model_mapper.demo.repository.BookRespository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BookService {
    @Autowired
    private BookRespository bookRespository;
    @Autowired
    private ModelMapper mapper;

    public void addBook(BookRequest bookRequest){
        //convert bookRequest object to book entity
        Book book=mapper.map(bookRequest, Book.class);
        //call the method of repo to save the entity
        book.setIsbn(generateIsbn());
        bookRespository.save(book);
    }
    public void updateBook(BookRequest bookRequest){
        //convert bookRequest object to book entity
        Book book=mapper.map(bookRequest, Book.class);
        //call the method of repo to save the book
        bookRespository.save(book);
    }
    public void deleteBook(int bookId){
        bookRespository.deleteById(bookId);
    }
    public BookResponse getById(int bookId){
        //get the book entity from DB
        Book book=bookRespository.findById(bookId).get();
        //convert book entity to bookResponse object
        BookResponse bookResponse=mapper.map(book, BookResponse.class);
        return bookResponse;
    }
    public List<BookResponse> getAllBooks(){
        //get the list of book entities from the DB
        List<Book> books=bookRespository.findAll();
       //convert book entity to book response objects
       List<BookResponse> bookResponses=books.stream()
               .map(book -> mapper.map(book, BookResponse.class))
               .toList();
       return bookResponses;
    }
    public List<BookResponse> getByAuthor(String author){
        //get the list of book entities from DB
        List<Book> books=bookRespository.findByAuthor(author);
        //convert book entity to bookResponse object
        List<BookResponse> bookResponses=books.stream()
                .map(book->mapper.map(book, BookResponse.class))
                .toList();
        return bookResponses;
    }
    private String generateIsbn(){
        return "ISBN-"+ UUID.randomUUID().toString().substring(0, 13);
    }
}
