package com.microservices.student_service.controller;

import com.microservices.student_service.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    List<Student> list = new ArrayList<>();

    @PostMapping
    public String addStudent(@RequestBody Student student) {
        list.add(student);
        return "Student Added";
    }

    @GetMapping
    public List<Student> getStudents() {
        return list;
    }
}