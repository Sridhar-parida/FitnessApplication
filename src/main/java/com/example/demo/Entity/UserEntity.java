package com.example.demo.Entity;

import jakarta.persistence.*;


@Entity
@Table(name = "usersss", uniqueConstraints = @UniqueConstraint(columnNames = "username"))
public class UserEntity {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String username;
private String password;
private String email;
private int age;

public Long getId() { return id; }
public void setId(Long id) { this.id = id; }


public String getUsername() { return username; }
public void setUsername(String username) { this.username = username; }


public String getPassword() { return password; }
public void setPassword(String password) { this.password = password; }


public int getAge() { return age; }
public void setAge(int age) { this.age = age; }


public String getEmail() { return email; }
public void setEmail(String email) { this.email = email; }
}