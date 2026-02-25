package com.library.management.entity;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name="users")
@Data
public class User {
  @Id
  @GeneratedValue (strategy = GenerationType.IDENTITY)
  private Integer id;
  private String username;
  private String password;
  private String fullname;
  private String role;

  public void setId(Integer id) {
    this.id = id;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public void setFullname(String fullname) {
    this.fullname = fullname;
  }

  public void setRole(String role) {
    this.role = role;
  }

  public Integer getId() {
    return id;
  }

  public String getUsername() {
    return username;
  }

  public String getPassword() {
    return password;
  }

  public String getFullname() {
    return fullname;
  }

  public String getRole() {
    return role;
  }
}
