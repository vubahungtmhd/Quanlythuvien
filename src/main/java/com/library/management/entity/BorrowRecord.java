package com.library.management.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table (name="borrow_records")
@Data
public class BorrowRecord {
  @Id
  @GeneratedValue (strategy = GenerationType.IDENTITY)
  private Integer id;
  @ManyToOne
  @JoinColumn (name="user_id")
  private User user;
  @ManyToOne
  @JoinColumn (name="book_id")
  private Book book;
  private LocalDate borrowDate;
  private LocalDate dueDate;

  public void setId(Integer id) {
    this.id = id;
  }

  public void setUser(User user) {
    this.user = user;
  }

  public void setBook(Book book) {
    this.book = book;
  }

  public void setBorrowDate(LocalDate borrowDate) {
    this.borrowDate = borrowDate;
  }

  public void setDueDate(LocalDate dueDate) {
    this.dueDate = dueDate;
  }

  public void setReturnDate(LocalDate returnDate) {
    this.returnDate = returnDate;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public void setNotes(String notes) {
    this.notes = notes;
  }

  public Integer getId() {
    return id;
  }

  public User getUser() {
    return user;
  }

  public Book getBook() {
    return book;
  }

  public LocalDate getBorrowDate() {
    return borrowDate;
  }

  public LocalDate getDueDate() {
    return dueDate;
  }

  public LocalDate getReturnDate() {
    return returnDate;
  }

  public String getStatus() {
    return status;
  }

  public String getNotes() {
    return notes;
  }

  private LocalDate returnDate;
  private String status;
  private String notes;
}
