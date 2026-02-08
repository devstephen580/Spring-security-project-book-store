package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BookDto{
  private String bookId;
  private Double price;
  private String author;
  private String description;
  private String name;

}
