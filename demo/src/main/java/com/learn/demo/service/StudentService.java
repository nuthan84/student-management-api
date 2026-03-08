package com.learn.demo.service;

import com.learn.demo.model.Student;
import com.learn.demo.repository.StudentRepository;
import com.learn.demo.exception.StudentNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get one student
    public Student getStudent(int id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    // Add single student
    public String addStudent(Student student) {
        studentRepository.save(student);
        return "Student added successfully!";
    }

    // Add multiple students
    public String addStudents(List<Student> students) {
        studentRepository.saveAll(students);
        return students.size() + " Students added successfully!";
    }

    // Update student
    public String updateStudent(int id, Student updatedStudent) {
        updatedStudent.setId(id);
        studentRepository.save(updatedStudent);
        return "Student updated successfully!";
    }

    // Delete student
    public String deleteStudent(int id) {
        studentRepository.deleteById(id);
        return "Student deleted successfully!";
    }
}
