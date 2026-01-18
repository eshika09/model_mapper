package com.example.using_model_mapper.demo.repository;

import com.example.using_model_mapper.demo.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRespository extends JpaRepository<Book, Integer> {
    //derived query
    List<Book> findByAuthor(String author);
}
