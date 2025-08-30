package com.liftup.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class AppUser {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String name;
    @NotBlank private String role; // DONOR, RECIPIENT, ADMIN
    @NotBlank private String phone;

    public AppUser() {}
    public AppUser(String name, String role, String phone){this.name=name;this.role=role;this.phone=phone;}
    public Long getId(){return id;}
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
    public String getRole(){return role;}
    public void setRole(String role){this.role=role;}
    public String getPhone(){return phone;}
    public void setPhone(String phone){this.phone=phone;}
}
