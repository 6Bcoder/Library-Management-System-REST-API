package com.example.Library.service;

import com.example.Library.model.IssuedBook;
import com.example.Library.model.User;

import java.util.List;

public interface IssuedBookService {
    void returnBook(Long issuedBookId);
    List<IssuedBook> getAllIssuedBooks();
    List<IssuedBook> getIssuedBooksByStudent(User student);
    long calculateFine(IssuedBook issuedBook);
    void issueBook(Long bookId, Long studentId, int days);
    List<IssuedBook> findByStudentId(Long studentId);
    void markAsReturned(Long issuedBookId);
}
