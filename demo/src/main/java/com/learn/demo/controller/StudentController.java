package com.learn.demo.controller;

import com.learn.demo.model.Student;
import com.learn.demo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService StudentService;

    // GET all students
    @GetMapping
    public List<Student> getAllStudents() {
        return StudentService.getAllStudents();
    }

    // GET one student
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {
        return StudentService.getStudent(id);
    }

    // POST - add single student
    @PostMapping
    public String addStudent(@Valid @RequestBody Student student) {
        return StudentService.addStudent(student);
    }

    // POST - add multiple students
    @PostMapping("/batch")
    public String addStudents(@Valid @RequestBody List<Student> students) {
        return StudentService.addStudents(students);
    }

    // PUT - update student
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @Valid @RequestBody Student updatedStudent) {
        return StudentService.updateStudent(id, updatedStudent);
    }

    // DELETE - delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        return StudentService.deleteStudent(id);
    }
}