package com.library.management.controller;

import com.library.management.entity.Admin;
import com.library.management.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admins")
public class AdminController {
  @Autowired
  private AdminRepository adminRepository;
  @PostMapping("/register")
  public Admin register(@RequestBody Admin admin)
  {
        return adminRepository.save(admin);
  }
  @PostMapping("login")
  public String login(@RequestBody Admin loginRequest){
    Admin admin= adminRepository.findByUserName(loginRequest.getUserName())
            .orElse(null);
    if(admin!=null&&admin.getPassWord().equals(loginRequest.getPassWord()))
      return "Đăng nhập thành công. Chào mừng: "+admin.getFullName();
    else
      return "Sai tên đăng nhập hoặc mật khẩu: ";
  }
}
