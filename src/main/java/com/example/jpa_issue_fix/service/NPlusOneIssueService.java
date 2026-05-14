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
public class NPlusOneIssueService {

    private final AuthorRepository authorRepository;
    private final Statistics statistics;

    public long triggerNPlusOne() {
        statistics.clear();

        long start = System.currentTimeMillis();
        List<Author> authors = authorRepository.findAll();

        for (Author author : authors) {

            author.getBooks().size();

            author.getBooks().forEach(book -> {
                book.getReviews().size();
            });
        }

        System.out.println("Queries: " + statistics.getPrepareStatementCount());
        long end = System.currentTimeMillis();
        return end - start;
    }
}