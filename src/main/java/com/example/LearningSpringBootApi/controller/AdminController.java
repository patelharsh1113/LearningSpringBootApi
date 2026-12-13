package com.example.LearningSpringBootApi.controller;

import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@PostAuthorize("hasRole('ADMIN')")
public class AdminController {




    @GetMapping("/reports")
    public String getReports() {
        return "Confidential reports";
    }



}