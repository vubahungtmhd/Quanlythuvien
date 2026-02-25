package com.library.management.repository;
import com.library.management.entity.Fine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FineRepository extends JpaRepository<Fine,Integer> {
  //tìm danh sách phiếu phạt chưa thanh toán theo trạng thái status
  List<Fine> findByStatus(String status);
}
