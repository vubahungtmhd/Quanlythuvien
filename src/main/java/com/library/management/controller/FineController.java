package com.library.management.controller;

import com.library.management.entity.Fine;
import com.library.management.repository.FineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fines")
public class FineController {
  @Autowired
  private FineRepository fineRepository;
  @GetMapping
  public List<Fine> getAllFine()
  {
    return fineRepository.findAll();
  }
  @PostMapping
  public Fine addFine(@RequestBody Fine fine)
  {
    return fineRepository.save(fine);
  }
  //Lấy danh sách phiếu phạt chưa thanh toán
  @GetMapping("/unpaid")
  public List<Fine> getUnpaidFine()
  {
    return fineRepository.findByStatus("UNPAID");
  }
  //Api để thanh toán tiền phạt và cập nhật status
  @PutMapping("/{id}/pay")
  public String payFine(@PathVariable Integer id)
  {
    Fine fine=fineRepository.findById(id)
            .orElseThrow(()->new RuntimeException("Không tìm thấy phiếu: "+ id));
    fine.setStatus("PAID");
    fineRepository.save(fine);
    return "Đã thanh toán thành công phiếu phạt ID: "+id;
  }
}
