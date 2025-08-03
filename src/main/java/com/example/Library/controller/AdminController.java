package com.example.Library.controller;

import com.example.Library.dto.BookDto;
import com.example.Library.dto.IssuedBookDto;
import com.example.Library.dto.UserDto;
import com.example.Library.model.Book;
import com.example.Library.model.IssuedBook;
import com.example.Library.model.User;
import com.example.Library.service.BookService;
import com.example.Library.service.IssuedBookService;
import com.example.Library.service.UserService;
import com.example.Library.util.DtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin")
public class AdminController {

    private final BookService bookService;
    private final UserService userService;
    private final IssuedBookService issuedBookService;

    @GetMapping("/books")
    public ResponseEntity<List<BookDto>> viewAllBooks() {
        List<Book> books = bookService.getAllBooks();
        return ResponseEntity.ok(DtoMapper.toBookDtoList(books));
    }

    @PostMapping("/books")
    public ResponseEntity<BookDto> addBook(@Valid @RequestBody BookDto bookDto) {
        Book book = new Book();
        book.setTitle(bookDto.getTitle());
        book.setAuthor(bookDto.getAuthor());
        book.setCategory(bookDto.getCategory());
        book.setDescription(bookDto.getDescription());
        book.setCopiesAvailable(bookDto.getCopiesAvailable());
        book.setAvailable(book.getCopiesAvailable() > 0);
        bookService.saveBook(book);
        return new ResponseEntity<>(DtoMapper.toBookDto(book), HttpStatus.CREATED);
    }

    @PutMapping("/books/{id}")
    public ResponseEntity<BookDto> updateBook(@PathVariable Long id, @Valid @RequestBody BookDto bookDto) {
        Book existingBook = bookService.getBookById(id);
        if (existingBook == null) {
            return ResponseEntity.notFound().build();
        }

        existingBook.setTitle(bookDto.getTitle());
        existingBook.setAuthor(bookDto.getAuthor());
        existingBook.setCategory(bookDto.getCategory());
        existingBook.setDescription(bookDto.getDescription());
        existingBook.setCopiesAvailable(bookDto.getCopiesAvailable());
        existingBook.setAvailable(existingBook.getCopiesAvailable() > 0);

        bookService.saveBook(existingBook);
        return ResponseEntity.ok(DtoMapper.toBookDto(existingBook));
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/users/students")
    public ResponseEntity<List<UserDto>> viewStudents() {
        List<User> students = userService.getAllStudents();
        return ResponseEntity.ok(students.stream().map(DtoMapper::toUserDto).toList());
    }

    @GetMapping("/issued")
    public ResponseEntity<List<IssuedBookDto>> viewIssuedBooks() {
        List<IssuedBook> issuedBooks = issuedBookService.getAllIssuedBooks();
        return ResponseEntity.ok(issuedBooks.stream().map(DtoMapper::toIssuedBookDto).toList());
    }


    @PostMapping("/issued")
    public ResponseEntity<Void> issueBook(@RequestParam Long bookId,
                                          @RequestParam Long studentId,
                                          @RequestParam int days) {
        issuedBookService.issueBook(bookId, studentId, days);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/issued/{id}/return")
    public ResponseEntity<Void> markAsReturned(@PathVariable("id") Long issuedBookId) {
        issuedBookService.markAsReturned(issuedBookId);
        return ResponseEntity.noContent().build();
    }
}
