package com.example.demo.service;

import com.example.demo.dto.BookDto;
import com.example.demo.entity.Book;
import com.example.demo.mapper.BookMapper;
import com.example.demo.repos.BookRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BookServiceImpl implements BookService{

  private BookRepository bookRepository;

  public BookServiceImpl(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
  }

  @Override
  public BookDto getBook(String bookId) {
    Book BookById = bookRepository.findByBookId(bookId);
    BookDto bookDto = new BookDto(BookById.getBookId(), BookById.getPrice(), BookById.getAuthor(), BookById.getName(), BookById.getDescription());
    return bookDto;
  }

  @Override
  public List<BookDto> getAllBooks() {
    List<Book> allBooks = bookRepository.findAll();
    List<BookDto> bookDtoList = new ArrayList<>();

    for (Book book : allBooks){

//    BookMapper accepts Book parameter and change it to dto
      bookDtoList.add(BookMapper.toDto(book));
    }
    return bookDtoList;
  }

  @Override
  public BookDto createBook(BookDto bookDto) {
    Book book = bookRepository.save(BookMapper.toEntity(bookDto));
    BookDto toDto = BookMapper.toDto(book);
    return toDto;
  }

  @Override
  public BookDto updateBookName(String bookId, BookDto bookDto) {
    Book bookById = bookRepository.findByBookId(bookId);
    if (bookById == null) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found.");
    }
//    bookById.setBookId(bookDto.getBookId());
    bookById.setPrice(bookDto.getPrice());
    bookById.setAuthor(bookDto.getAuthor());
    bookById.setName(bookDto.getName());
    bookById.setDescription(bookDto.getDescription());

    return BookMapper.toDto(bookRepository.save(bookById));
  }

  @Override
  public void deleteBook(String bookId) {
    bookRepository.deleteById(bookId);
  }
}
