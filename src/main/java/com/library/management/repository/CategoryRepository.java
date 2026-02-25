package com.library.management.repository;
import com.library.management.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;//Thu vien spring
import org.springframework.stereotype.Repository;


@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
  //JpaRepository thư viện của spring sẽ tự tạo ra các phương thức để thao tác với Sql

}
