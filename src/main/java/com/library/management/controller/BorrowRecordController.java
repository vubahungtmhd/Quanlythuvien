package com.library.management.controller;

import com.library.management.entity.BorrowRecord;
import com.library.management.entity.Fine;
import com.library.management.repository.FineRepository;
import com.library.management.repository.BorrowRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/borrow_records")
public class BorrowRecordController {
  @Autowired
  private BorrowRecordRepository borrowRecordRepository;
  @Autowired
  private FineRepository fineRepository;
  @GetMapping
  public List<BorrowRecord> getAllRecords() {
    return borrowRecordRepository.findAll();
  }

  @PostMapping
  public BorrowRecord addRecord(@RequestBody BorrowRecord borrow_Record)
  {
    return borrowRecordRepository.save(borrow_Record);
  }
  @PutMapping("/{id}/return") //Dùng để cập nhật dữ liệu
  public String returnBook(@PathVariable Integer id)//Lấy số từ đường dẫn URL và gán nó thành id trong hàm
  {
     BorrowRecord record=borrowRecordRepository.findById(id)
             .orElseThrow(()->new RuntimeException("Không tìm thấy bản ghi mượn"));
     record.setReturnDate(LocalDate.now());
     borrowRecordRepository.save(record);
     //Kiểm tra xem quá hạn hay không
    if(record.getReturnDate()!=null&&record.getDueDate()!=null&&record.getReturnDate().isAfter(record.getDueDate()))
    {
      //Chuyển đổi thành tổng số ngày tính từ 1/1/1970
      long start=record.getDueDate().toEpochDay();
      long end=record.getReturnDate().toEpochDay();
      long dayLates=end-start;
      //Chuyển đổi số ngày late và đơn giá sang kiểu BigDecimal
      BigDecimal days=BigDecimal.valueOf(dayLates);
      BigDecimal rate= new BigDecimal("5000");
      BigDecimal fineAmount =days.multiply(rate);

      //Khởi tạo đối tượng để lưu xuống database
      Fine newFine= new Fine();
      newFine.setBorrowRecord(record);
      newFine.setAmount(fineAmount);
      newFine.setReason("Tiền phạt: "+fineAmount+" Do Trễ: "+dayLates+" ngày");
      newFine.setStatus("UNPAID");
      fineRepository.save(newFine);
      return "Đã trả sách trễ: "+dayLates+" ngày. Tiền phạt:  "+fineAmount+"  VND.";
    }
      return "Đã trả đúng hạn";
  }
}