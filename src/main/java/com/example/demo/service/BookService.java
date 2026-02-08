package com.example.demo.service;

import com.example.demo.dto.BookDto;
import java.util.List;

public interface BookService {
  public BookDto getBook(String  bookId);

  public List<BookDto> getAllBooks();

  public BookDto createBook (BookDto bookDto);

  public BookDto updateBookName(String bookId, BookDto bookDto);

  void deleteBook(String bookId);
}
