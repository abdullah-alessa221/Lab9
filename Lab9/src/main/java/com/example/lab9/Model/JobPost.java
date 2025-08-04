package com.example.lab9.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JobPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Title is required!")
    @Size(min = 5, message = "Title must be more than 4 characters and less than or equal 50")
    @Column(columnDefinition = "varchar(50) not null")
    private String title;

    @NotEmpty(message = "Description is required!")
    @Size(max = 200, message = "Max description length is 200")
    @Column(columnDefinition = "varchar(200) not null")
    private String description;

    @NotEmpty(message = "location is required!")
    @Size(max = 50, message = "Max location characters length is 50")
    @Column(columnDefinition = "varchar(50) not null")
    private String location;

    @NotNull(message = "Salary is required!")
    @Positive(message = "Must be a non-negative number.")
    @Column(columnDefinition = "int not null")
    private Integer salary;

    @Column(columnDefinition = "DATE NOT NULL")
    private LocalDate posting_date;


}
