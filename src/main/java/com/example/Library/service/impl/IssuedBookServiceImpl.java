package com.example.Library.service.impl;

import com.example.Library.exception.ResourceNotFoundException;
import com.example.Library.model.Book;
import com.example.Library.model.IssuedBook;
import com.example.Library.model.User;
import com.example.Library.repository.BookRepository;
import com.example.Library.repository.IssuedBookRepository;
import com.example.Library.repository.UserRepository;
import com.example.Library.service.IssuedBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IssuedBookServiceImpl implements IssuedBookService {

    private final IssuedBookRepository issuedBookRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    @Override
    public void issueBook(Long bookId, Long studentId, int days) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with ID: " + bookId));

        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + studentId));

        if (book.getCopiesAvailable() <= 0) {
            throw new RuntimeException("No copies available for book with ID: " + bookId);
        }

        book.setCopiesAvailable(book.getCopiesAvailable() - 1);
        book.setAvailable(book.getCopiesAvailable() > 0);
        bookRepository.save(book);

        IssuedBook issuedBook = new IssuedBook();
        issuedBook.setBook(book);
        issuedBook.setStudent(student);
        issuedBook.setIssueDate(LocalDate.now());
        issuedBook.setDueDate(LocalDate.now().plusDays(days));
        issuedBook.setReturned(false);

        issuedBookRepository.save(issuedBook);
    }

    @Override
    public void returnBook(Long issuedBookId) {
        IssuedBook issuedBook = issuedBookRepository.findById(issuedBookId)
                .orElseThrow(() -> new ResourceNotFoundException("Issued book not found with ID: " + issuedBookId));

        if (issuedBook.isReturned()) {
            throw new RuntimeException("Book has already been returned.");
        }

        issuedBook.setReturned(true);
        issuedBook.setReturnDate(LocalDate.now());
        issuedBookRepository.save(issuedBook);

        // Update book availability
        Book book = issuedBook.getBook();
        book.setCopiesAvailable(book.getCopiesAvailable() + 1);
        book.setAvailable(true);
        bookRepository.save(book);
    }

    @Override
    public List<IssuedBook> getAllIssuedBooks() {
        return issuedBookRepository.findAll();
    }

    @Override
    public List<IssuedBook> getIssuedBooksByStudent(User student) {
        return issuedBookRepository.findByStudent(student);
    }

    @Override
    public List<IssuedBook> findByStudentId(Long studentId) {
        return issuedBookRepository.findByStudentId(studentId);
    }

    @Override
    public void markAsReturned(Long issuedBookId) {
        returnBook(issuedBookId);
    }

    @Override
    public long calculateFine(IssuedBook issuedBook) {
        LocalDate today = LocalDate.now();
        LocalDate dueDate = issuedBook.getDueDate();

        if (!issuedBook.isReturned() && today.isAfter(dueDate)) {
            long overdueDays = ChronoUnit.DAYS.between(dueDate, today);
            return overdueDays * 10; // ₹10 fine per day
        } else {
            return 0;
        }
    }
}
