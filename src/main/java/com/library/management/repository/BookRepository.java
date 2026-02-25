package com.library.management.repository;
import com.library.management.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface BookRepository extends JpaRepository<Book,Integer> {
  //Spring boot sẽ tạo các hàm thao tác với SQL
}
