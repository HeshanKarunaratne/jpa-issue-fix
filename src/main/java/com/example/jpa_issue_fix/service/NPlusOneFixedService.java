package com.example.jpa_issue_fix.service;

import com.example.jpa_issue_fix.entity.Author;
import com.example.jpa_issue_fix.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.stat.Statistics;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Heshan Karunaratne
 */
@Service
@RequiredArgsConstructor
public class NPlusOneFixedService {

    private final AuthorRepository authorRepository;
    private final Statistics statistics;

    public List<Author> triggerNPlusOne() {
        statistics.clear();
        long start = System.currentTimeMillis();
        List<Author> authors = authorRepository.findAllWithBooks();
        System.out.println("Queries: " + statistics.getPrepareStatementCount() + " Execution time: " + (System.currentTimeMillis() - start) + " ms");
        return authors;
    }
}