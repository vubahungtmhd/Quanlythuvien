package com.library.management.controller;
import com.library.management.entity.Book;
import com.library.management.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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


  //Cập nhật sách ( sửa thông tin, thay đổi số lượng)
  @PutMapping("/{id}")
  public ResponseEntity<Book> updateBook(@PathVariable Integer id, @RequestBody Book bookDetails)
  {
    return bookRepository.findById(id).map(book ->{
      book.setTitle(bookDetails.getTitle());
      book.setAuthor(bookDetails.getAuthor());
      book.setQuantity(bookDetails.getQuantity());
      Book updateBook = bookRepository.save(book);
      return ResponseEntity.ok(updateBook);
    }).orElse(ResponseEntity.notFound().build());
  }
  //Xóa sách
  @DeleteMapping("/{id}")
  public ResponseEntity<String> deleteBook(@PathVariable Integer id)
  {
    if(bookRepository.existsById(id))
    {
      bookRepository.deleteById(id);
      return ResponseEntity.ok("Đã xóa sách có ID: "+id);
    }
    return ResponseEntity.notFound().build();
  }
  //Hàm tìm kiếm theo tên hoặc theo tác giả
  @GetMapping("/search")
  public List<Book> searchBook(@RequestParam(required =false) String title, @RequestParam(required =false)String author)
  {
    if(title!=null)
    {
      return bookRepository.findByTitleContainingIgnoreCase(title);
    }
    else if(author!=null){
      return bookRepository.findByAuthorContainingIgnoreCase(author);
    }
    return bookRepository.findAll();
  }
}
