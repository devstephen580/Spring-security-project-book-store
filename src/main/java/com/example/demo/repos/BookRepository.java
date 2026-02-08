package com.example.demo.repos;

import com.example.demo.dto.BookDto;
import com.example.demo.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BookRepository extends JpaRepository<Book, String> {

  Book findByBookId (String bookId);

}
