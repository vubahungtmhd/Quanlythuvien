package com.library.management.controller;

import com.library.management.entity.User;
import com.library.management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //Trả về dữ liệu
@RequestMapping("/api/users")//Đường dẫn để các yêu cầu đến với controller
public class UserController {
  @Autowired
  private UserRepository userRepository;
  @GetMapping //Lấy tất cả thông tin của user
  public List<User> getAllUsers()
  {
    return userRepository.findAll();
  }
  @PostMapping
  public User addUser(@RequestBody User user)
  {
    return userRepository.save(user);
  }
}
