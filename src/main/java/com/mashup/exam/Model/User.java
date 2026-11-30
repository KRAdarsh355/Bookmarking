package com.mashup.exam.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Username is required.")
    @Size(min = 3, max = 30, message = "Username must be 3 to 30 characters.")
    @Pattern(regexp = "[A-Za-z0-9_.-]*",
             message = "Username can only contain letters, numbers, dot, underscore and hyphen.")
    @Column(unique = true)
    private String username;

    @NotBlank(message = "Password is required.")
    @Size(min = 6, max = 72, message = "Password must be 6 to 72 characters.")
    private String password;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}