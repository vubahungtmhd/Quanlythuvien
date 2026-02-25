package com.library.management.entity;
import jakarta.persistence.*; //kết nôi database
import lombok.Data;
@Entity
@Table(name= "books")
@Data //Sử dụng lombok để thêm các phương thức setter, getter và toString
public class Book {
  @Id //Nhấn mạnh cái id bên dưới là primary key
  @GeneratedValue(strategy = GenerationType.IDENTITY)//Tự động đánh id
  private Integer id;
  private String title;
  private String author;
  private Integer quantity;
  private Integer available_quantity;
  private Integer isbn;
  @ManyToOne //Nhiều book thuộc 1 category
  @JoinColumn(name="category_id")//tên cột foreign trong database
  private Category category; //Lưu trữ 1 đối tượng category thay vì chỉ mỗi id

  public void setId(Integer id) {
    this.id = id;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public void setAuthor(String author) {
    this.author = author;
  }

  public void setQuantity(Integer quantity) {
    this.quantity = quantity;
  }

  public void setAvailable_quantity(Integer available_quantity) {
    this.available_quantity = available_quantity;
  }

  public void setIsbn(Integer isbn) {
    this.isbn = isbn;
  }

  public void setCategory(Category category) {
    this.category = category;
  }

  public Integer getId() {
    return id;
  }

  public String getTitle() {
    return title;
  }

  public String getAuthor() {
    return author;
  }

  public Integer getQuantity() {
    return quantity;
  }

  public Integer getAvailable_quantity() {
    return available_quantity;
  }

  public Integer getIsbn() {
    return isbn;
  }

  public Category getCategory() {
    return category;
  }
}
