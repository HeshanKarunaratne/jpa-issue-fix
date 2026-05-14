package com.example.jpa_issue_fix.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * @author Heshan Karunaratne
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String comment;

    @ManyToOne(fetch = FetchType.LAZY)
    private Book book;
}