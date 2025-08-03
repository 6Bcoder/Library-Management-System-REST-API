package com.example.Library.repository;

import com.example.Library.model.IssuedBook;
import com.example.Library.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IssuedBookRepository extends JpaRepository<IssuedBook, Long> {

    List<IssuedBook> findByStudent(User student);
    List<IssuedBook> findByStudentId(Long studentId);
}
