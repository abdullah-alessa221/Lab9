package com.example.lab9.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name is required!")
    @Size(min = 5, max = 40, message = "Name should be between 5 and 40 characters!")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "Must contain only characters (no numbers).")
    @Column(columnDefinition = "varchar(40) not null")
    private String name;

    @Email(message = "Must be a valid email format.")
    @Column(columnDefinition = "varchar(50) unique ")
    private String email;

    @NotEmpty(message = "Password is required!")
    @Size(min = 8, max = 100, message = "Password should be between 8 and 100 characters")
    @Column(columnDefinition = "varchar(100) not null")
    private String password;

    @NotNull(message = "Age is required!")
    @Min(value = 21, message = "Sorry,only accept greater than 20 years. ")
    @Positive(message = "Age must be positive")
    @Column(columnDefinition = "int not null")
    private Integer age;

    @NotEmpty(message = "Role is required!")
    @Pattern(regexp = "^(JOB_SEEKER|EMPLOYER)$", message = "Role must be either JOB_SEEKER or EMPLOYER")
    @Column(columnDefinition = "varchar(20) not null")
    private String role;





}
