package com.learn.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Name cannot be empty!")
    @Size(min = 2, max = 30, message = "Name must be between 2 and 30 characters!")
    private String name;

    @NotBlank(message = "Email cannot be empty!")
    @Email(message = "Please enter a valid email!")
    @Column(unique = true)
    private String email;
}