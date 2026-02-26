package com.library.management.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="admins")
@Data
public class Admin {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;
  @Column(unique=true,nullable=false)
  private String userName;
  private String fullName;
  @Column(nullable = false)
  private String passWord;
  private String role;

  public void setRole(String role) {
    this.role = role;
  }

  public String getRole() {
    return role;
  }
//Sau này hãy thêm phân quyền cho Admin quản lý tất cả admin và cũng thêm được sách, và chỉ thêm sách...

  public Integer getId() {
    return id;
  }

  public String getUserName() {
    return userName;
  }

  public String getFullName() {
    return fullName;
  }

  public String getPassWord() {
    return passWord;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public void setUserName(String userName) {
    this.userName = userName;
  }

  public void setFullName(String fullName) {
    this.fullName = fullName;
  }

  public void setPassWord(String passWord) {
    this.passWord = passWord;
  }

}
