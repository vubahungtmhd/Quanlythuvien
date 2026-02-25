package com.library.management.repository;

import com.library.management.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin,Integer> {
  Optional<Admin> findByUserName(String userName);
  //Hàm chức năng đăng nhập
}
