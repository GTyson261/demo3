package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//Controller

public class HomeController {
    @GetMapping("/home")
    public String welcome(){
        return "Hi,Welcome to the video!";

    }
}
