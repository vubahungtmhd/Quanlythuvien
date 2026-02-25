package com.library.management.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Table (name="fines")
@Data
public class Fine {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  public Integer getId() {
    return id;
  }

  public BorrowRecord getBorrowRecord() {
    return borrowRecord;
  }

  public BigDecimal getAmount() {
    return amount;
  }

  public String getStatus() {
    return status;
  }

  public String getReason() {
    return reason;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public void setBorrowRecord(BorrowRecord borrowRecord) {
    this.borrowRecord = borrowRecord;
  }

  public void setAmount(BigDecimal amount) {
    this.amount = amount;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public void setReason(String reason) {
    this.reason = reason;
  }

  @ManyToOne
  @JoinColumn (name="borrow_record_id")
  private BorrowRecord borrowRecord;
  @Column(precision= 10,scale =2)
  private BigDecimal amount;
  private String status;
  private String reason;
}
