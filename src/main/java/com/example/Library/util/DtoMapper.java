package com.example.Library.util;

import com.example.Library.dto.BookDto;
import com.example.Library.dto.IssuedBookDto;
import com.example.Library.dto.UserDto;
import com.example.Library.model.Book;
import com.example.Library.model.IssuedBook;
import com.example.Library.model.User;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class DtoMapper {

    public static BookDto toBookDto(Book book) {
        if (book == null) return null;
        BookDto dto = new BookDto();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setCategory(book.getCategory());
        dto.setDescription(book.getDescription());
        dto.setCopiesAvailable(book.getCopiesAvailable());
        return dto;
    }

    public static IssuedBookDto toIssuedBookDto(IssuedBook issuedBook) {
        if (issuedBook == null) return null;
        IssuedBookDto dto = new IssuedBookDto();
        dto.setId(issuedBook.getId());
        dto.setBook(toBookDto(issuedBook.getBook()));
        dto.setStudent(toUserDto(issuedBook.getStudent()));
        dto.setIssueDate(issuedBook.getIssueDate());
        dto.setDueDate(issuedBook.getDueDate());
        dto.setReturnDate(issuedBook.getReturnDate());
        dto.setReturned(issuedBook.isReturned());
        return dto;
    }

    public static UserDto toUserDto(User user) {
        if (user == null) return null;
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setName(user.getName());
        dto.setRole(user.getRole());
        return dto;
    }

    public static List<BookDto> toBookDtoList(List<Book> books) {
        if (books == null) return Collections.emptyList();
        return books.stream().map(DtoMapper::toBookDto).collect(Collectors.toList());
    }

    public static List<IssuedBookDto> toIssuedBookDtoList(List<IssuedBook> issuedBooks) {
        if (issuedBooks == null) return Collections.emptyList();
        return issuedBooks.stream().map(DtoMapper::toIssuedBookDto).collect(Collectors.toList());
    }
}
