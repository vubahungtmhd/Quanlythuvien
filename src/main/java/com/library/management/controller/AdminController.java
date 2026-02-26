package com.library.management.controller;

import com.library.management.entity.Admin;
import com.library.management.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
  @PostMapping("/login")
  public Admin login(@RequestBody Admin loginRequest){
    Admin admin= adminRepository.findByUserName(loginRequest.getUserName())
            .orElse(null);
    if(admin!=null&&admin.getPassWord().equals(loginRequest.getPassWord()))
      return admin;
    else
      return null;
  }
  //Lấy danh sách admin
  @GetMapping
  public List<Admin> getAllAdmin(){
    return adminRepository.findAll();
  }
  //Xóa admin
  @DeleteMapping("{id}")
  public String deleteAdmin(@PathVariable Integer id)
  {
    adminRepository.deleteById(id);
    return "Đã xóa Admin có ID: "+id;
  }
}
