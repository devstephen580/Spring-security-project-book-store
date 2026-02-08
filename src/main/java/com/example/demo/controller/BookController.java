package com.example.demo.controller;

import com.example.demo.dto.BookDto;
import com.example.demo.entity.Book;
import com.example.demo.repos.BookRepository;
import com.example.demo.service.BookService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/book-store")
public class BookController {

  public BookController(BookService bookService) {
    this.bookService = bookService;
  }


  private BookService bookService;

  @GetMapping("/welcome")
  public ResponseEntity<String> welcomePage(){
    return new ResponseEntity<>("Welcome to Java Books", HttpStatus.OK);
  }

  @GetMapping("/getbook/{bookId}")
  @PreAuthorize("hasRole('USER')")
  public ResponseEntity<BookDto> getBookById(@PathVariable String bookId){
    return new ResponseEntity<>(bookService.getBook(bookId), HttpStatus.OK);
  }


  @GetMapping("/getallbooks")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<List<BookDto>> getAllBook(){

    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    System.out.println(auth.getAuthorities());


    return new ResponseEntity<>(bookService.getAllBooks(), HttpStatus.OK);
  }

  @PostMapping("/createbook")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<String> createBook(@RequestBody BookDto bookDto){
    bookService.createBook(bookDto);
    return new ResponseEntity<>("Book created successfully", HttpStatus.CREATED);
  }


  @PutMapping("/uptdatebook/{bookId}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<BookDto> updateBook(@PathVariable String bookId, @RequestBody BookDto bookDto){

    BookDto updatedBooks = bookService.updateBookName(bookId, bookDto);
    return new ResponseEntity<>(updatedBooks, HttpStatus.CREATED);
  }

  @DeleteMapping("/deletebook/{bookId}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<String> deleteBook(@PathVariable String bookId){
    bookService.deleteBook(bookId);
    return new ResponseEntity<>("Book deleted successfully", HttpStatus.CREATED);
  }
}
