package com.example.Library.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class IssuedBookDto {
    private Long id;
    private BookDto book;
    private UserDto student;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private boolean returned;
    private long fine;
}
