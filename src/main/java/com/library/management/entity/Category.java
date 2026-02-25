package com.library.management.entity;
import jakarta.persistence .*;
import lombok.Data;
@Entity //Tạo liên kết class này với table trong SQL
@Table(name = "categories") //trỏ tới tên bảng trong Sql
@Data //tự động tạo ra getter, setter, toString dựa vào lombok
public class Category {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY) //Tự động tăng số
  private Integer id; //Kiểu đối tượng để tránh nhận giá trị nu
  @Column(name ="catgname",nullable = false)
  private String categoryName;

  public void setId(Integer id) {
    this.id = id;
  }

  public void setCategoryName(String categoryName) {
    this.categoryName = categoryName;
  }

  public Integer getId() {
    return id;
  }

  public String getCategoryName() {
    return categoryName;
  }
}
