package com.example.Library.controller;

import com.example.Library.dto.BookDto;
import com.example.Library.service.BookService;
import com.example.Library.util.DtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    @GetMapping
    public ResponseEntity<List<BookDto>> searchBooks(@RequestParam(value = "keyword", required = false) String keyword) {
        if (keyword != null && !keyword.isBlank()) {
            return ResponseEntity.ok(DtoMapper.toBookDtoList(bookService.searchBooks(keyword)));
        } else {
            return ResponseEntity.ok(DtoMapper.toBookDtoList(bookService.getAllBooks()));
        }
    }
}
