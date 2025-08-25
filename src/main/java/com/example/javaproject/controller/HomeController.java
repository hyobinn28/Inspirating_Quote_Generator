package com.example.javaproject.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller that forwards the root URL ("/") to the static index page.  Without
 * this controller Spring Boot would return a 404 for the root because the
 * default static resource mapping only serves files when they are explicitly
 * requested by name.  By redirecting to {@code /index.html} we present the
 * single page application to the user when they visit the site root.
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        // forward instead of redirect to keep the URL as "/"
        return "forward:/index.html";
    }
}