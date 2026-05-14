package com.example.jpa_issue_fix.repository;

import com.example.jpa_issue_fix.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Heshan Karunaratne
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}
