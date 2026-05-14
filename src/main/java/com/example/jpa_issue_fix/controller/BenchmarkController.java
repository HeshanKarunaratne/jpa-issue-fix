package com.example.jpa_issue_fix.controller;

import com.example.jpa_issue_fix.service.NPlusOneFixedService;
import com.example.jpa_issue_fix.service.NPlusOneIssueService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Heshan Karunaratne
 */
@RestController
@RequiredArgsConstructor
public class BenchmarkController {

    private final NPlusOneIssueService nPlusOneIssueService;
    private final NPlusOneFixedService nPlusOneFixedService;

    @GetMapping("/nplusone")
    public String nplusone() {
        long time = nPlusOneIssueService.triggerNPlusOne();
        return "Execution time: " + time + " ms";
    }

    @GetMapping("/nplusonefixed")
    public String nplusonefixed() {
        long time = nPlusOneFixedService.triggerNPlusOne();
        return "Execution time: " + time + " ms";
    }
}