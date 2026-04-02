package com.klu.springmvc;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class StudentController {

    Map<Integer, Student> students = new HashMap<>();

    public StudentController() {
        students.put(1, new Student(1, "Naga", "CSE"));
        students.put(2, new Student(2, "Lakshmi", "ECE"));
    }

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable int id) {
        if (id <= 0) {
            throw new InvalidInputException("ID must be positive");
        }

        Student s = students.get(id);
        if (s == null) {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }

        return s;
    }
}