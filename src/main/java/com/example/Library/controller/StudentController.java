package com.example.Library.controller;

import com.example.Library.dto.BookDto;
import com.example.Library.dto.IssuedBookDto;
import com.example.Library.model.Book;
import com.example.Library.model.IssuedBook;
import com.example.Library.model.User;
import com.example.Library.service.BookService;
import com.example.Library.service.IssuedBookService;
import com.example.Library.service.UserService;
import com.example.Library.util.DtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/student")
public class StudentController {

    private final BookService bookService;
    private final UserService userService;
    private final IssuedBookService issuedBookService;

    @GetMapping("/books/available")
    public ResponseEntity<List<BookDto>> viewAvailableBooks() {
        List<Book> availableBooks = bookService.getAvailableBooks();
        return ResponseEntity.ok(DtoMapper.toBookDtoList(availableBooks));
    }

    @PostMapping("/issued")
    public ResponseEntity<Void> issueBook(@RequestParam Long bookId, Authentication authentication) {
        String username = authentication.getName();
        User student = userService.getUserByUsername(username);
        issuedBookService.issueBook(bookId, student.getId(), 7);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/issued")
    public ResponseEntity<List<IssuedBookDto>> viewIssuedBooks(Authentication authentication) {
        String username = authentication.getName();
        User student = userService.getUserByUsername(username);
        List<IssuedBook> issuedBooks = issuedBookService.findByStudentId(student.getId());

        List<IssuedBookDto> issuedBookDtos = issuedBooks.stream()
                .map(issuedBook -> {
                    IssuedBookDto dto = DtoMapper.toIssuedBookDto(issuedBook);
                    dto.setFine(issuedBookService.calculateFine(issuedBook));
                    return dto;
                })
                .toList();

        return ResponseEntity.ok(issuedBookDtos);
    }

    @PutMapping("/issued/{id}/return")
    public ResponseEntity<Void> returnBook(@PathVariable Long id, Authentication authentication) {
        issuedBookService.returnBook(id);
        return ResponseEntity.noContent().build();
    }
}
