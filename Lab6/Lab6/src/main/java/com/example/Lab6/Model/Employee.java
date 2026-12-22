package com.example.Lab6.Model;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Employee {


    @NotEmpty(message = "ID should be not empty")
    @Size(min = 3, message = "ID length should be more than 2 characters")
    private String ID;

    @NotEmpty(message = "Name should be not empty")
    @Size(min = 5, message = "length of name should be more than 4 characters")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "Name must contain only characters not number")
    private String name;

    @NotEmpty(message = "Email should be not empty")
    @Email
    private String email;



    @NotEmpty(message = "Phone number should not be empty")
    @Pattern(regexp = "^05[0-9]{8}$", message = "Phone number must start with 05")
    @Size(min = 10, max = 10, message = "phone number should be exactly 10")
    private String phoneNumber;


    @NotNull(message = "age should be not null")
    @Positive(message = "age should be positive")
    @Min(value = 26,message = "age should be greater than 25")
    private int age;



    @NotEmpty(message = "position should not be empty")
    @Pattern(regexp = "^(supervisor|coordinator)$", message = "position must be supervisor or coordinator")
    private String position;
    private boolean onLeave=false;


    @NotNull(message = "date cannot be null")
    @PastOrPresent(message = "date should be past or present not future")
    private LocalDateTime hireDate;


    @NotNull(message = "annual leave cannot be null")
    @Positive(message = "annual leave should be 1 or greater")
    private int AnnualLeave;
}// end class



