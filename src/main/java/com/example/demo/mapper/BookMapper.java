package com.example.demo.mapper;

import com.example.demo.dto.BookDto;
import com.example.demo.entity.Book;

public class BookMapper {

//  private BookDto bookDto;

  public static BookDto toDto (Book book){
    BookDto bookDto = new BookDto(book.getBookId(), book.getPrice(), book.getAuthor(), book.getDescription(), book.getName());
    return bookDto;
  }

  public static Book toEntity (BookDto bookDto){
    Book book = new Book(bookDto.getBookId(), bookDto.getPrice(), bookDto.getAuthor(), bookDto.getAuthor(), bookDto.getDescription());
    return book;
  }
}
