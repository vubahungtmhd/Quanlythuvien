package com.library.management.controller;
import com.library.management.entity.Category;
import com.library.management.repository.CategoryRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
@RestController //Trả về dữ liệu
@RequestMapping("/api/categories") //Mọi yêu cầu đến controller đều phải đi qua đường dẫn này
public class CategoryController {
  @Autowired //Báo với spring là cần dùng CategoryRepository
    private CategoryRepository categoryRepository;
  @GetMapping
  public List<Category> getAllCategories()
  {
    return categoryRepository.findAll();
    //Controllẻr gọi repository xuống để nhờ Sql quét toàn bộ bảng categories
  }

  @PostMapping //Gửi submit lên hệ thống
  public Category addCategory(@RequestBody Category category)
  //Khi gửi dữ liệu Json, RequestBody tự động chuyển đổi cho phù hợp với dữ liệu trong class Category
  {
    return categoryRepository.save(category);
  }
}
