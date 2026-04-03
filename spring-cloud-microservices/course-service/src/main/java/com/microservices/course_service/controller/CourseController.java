package com.microservices.course_service.controller;

import com.microservices.course_service.model.Course;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    List<Course> list = new ArrayList<>();

    @PostMapping
    public String addCourse(@RequestBody Course course) {
        list.add(course);
        return "Course Added";
    }

    @GetMapping
    public List<Course> getCourses() {
        return list;
    }
}