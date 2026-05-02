package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Home controller that redirects the root URL to the employee list.
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "redirect:/employees";
    }
}
