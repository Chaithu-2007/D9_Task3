package com.example.Task3.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping ("/student")
    public String details(){
        return "Student Details";
    }

    @GetMapping ("/name")
    public String call(){
        return "Chaithuu";
    }

    @GetMapping ("dep")
    public String department(){
        return "AI&DS";
    }

    
}
