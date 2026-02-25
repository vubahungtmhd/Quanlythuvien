package com.library.management.controller;
import com.library.management.entity.Book;
import com.library.management.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
  @Autowired

  private BookRepository bookRepository;
  @GetMapping//Hàm lấy tất cả sách
  public List<Book> getAllBooks()
  {
    return bookRepository.findAll();
  }
  @PostMapping //Hàm thêm sách mới
  public Book addBook(@RequestBody Book book)
  {
    return bookRepository.save(book);
  }
  //Hibernet sẽ tự động đi tìm id trong sách

}
