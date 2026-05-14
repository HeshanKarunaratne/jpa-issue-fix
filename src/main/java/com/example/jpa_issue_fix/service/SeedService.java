package com.example.jpa_issue_fix.service;

import com.example.jpa_issue_fix.entity.Author;
import com.example.jpa_issue_fix.entity.Book;
import com.example.jpa_issue_fix.entity.Review;
import com.example.jpa_issue_fix.repository.AuthorRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Heshan Karunaratne
 */
@Service
@RequiredArgsConstructor
public class SeedService {

    private final AuthorRepository authorRepository;

    @PostConstruct
    public void seed() {

        if (authorRepository.count() > 0) {
            return;
        }

        List<Author> authors = new ArrayList<>();

        for (int i = 1; i <= 1000; i++) {

            Author author = Author.builder()
                    .name("Author " + i)
                    .build();

            List<Book> books = new ArrayList<>();

            for (int j = 1; j <= 10; j++) {

                Book book = Book.builder()
                        .title("Book " + j)
                        .author(author)
                        .build();

                List<Review> reviews = new ArrayList<>();

                for (int k = 1; k <= 10; k++) {

                    Review review = Review.builder()
                            .comment("Review " + k)
                            .book(book)
                            .build();

                    reviews.add(review);
                }

                book.setReviews(reviews);
                books.add(book);
            }

            author.setBooks(books);
            authors.add(author);
        }

        authorRepository.saveAll(authors);

        System.out.println("Seed completed");
    }
}