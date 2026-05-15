package com.example.jpa_issue_fix.repository;

import com.example.jpa_issue_fix.entity.Author;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author Heshan Karunaratne
 */
@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    @Query("""
                SELECT a
                FROM Author a
                LEFT JOIN FETCH a.books
            """)
    List<Author> findAllWithBooks();

    @EntityGraph(attributePaths = "books")
    List<Author> findAll();
}