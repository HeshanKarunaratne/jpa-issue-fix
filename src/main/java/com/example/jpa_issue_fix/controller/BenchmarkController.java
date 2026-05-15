package com.example.jpa_issue_fix.controller;

import com.example.jpa_issue_fix.entity.Author;
import com.example.jpa_issue_fix.service.NPlusOneFixedService;
import com.example.jpa_issue_fix.service.NPlusOneIssueService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author Heshan Karunaratne
 */
@RestController
@RequiredArgsConstructor
public class BenchmarkController {

    private final NPlusOneIssueService nPlusOneIssueService;
    private final NPlusOneFixedService nPlusOneFixedService;

    @GetMapping("/nplusone")
    public List<Author> nplusone() {
        return nPlusOneIssueService.triggerNPlusOne();
    }

    @GetMapping("/nplusonefixed")
    public List<Author> nplusonefixed() {
        return nPlusOneFixedService.triggerNPlusOne();
    }
}