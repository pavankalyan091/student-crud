package com.college.student_crud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.college.student_crud.entity.Student;
import com.college.student_crud.StudentRepo.StudentRepo;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000") // allow React frontend
public class StudentController {

    @Autowired
    private StudentRepo studentRepo;

    //  Add student
    @PostMapping("/students")
    public ResponseEntity<Student> saveStudent(@RequestBody Student student) {
        return ResponseEntity.status(201).body(studentRepo.save(student));
    }

    // Get all students
    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentRepo.findAll();
        return ResponseEntity.ok(students);
    }

    // Update student by ID
    @PutMapping("/students/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id " + id));

        student.setStudentName(studentDetails.getStudentName());
        student.setStudentEmail(studentDetails.getStudentEmail());
        student.setStudentAddress(studentDetails.getStudentAddress());

        Student updatedStudent = studentRepo.save(student);
        return ResponseEntity.ok(updatedStudent);
    }

    //  Delete student by ID
    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id " + id));

        studentRepo.delete(student);
        return ResponseEntity.noContent().build();
    }
}
