package com.example.studentcrud.controller;

import com.example.studentcrud.model.student;
import com.example.studentcrud.service.studentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class studentController {

    @Autowired
    private studentService studentService;

    // CREATE - Add new student
    @PostMapping
    public ResponseEntity<student> createStudent(@RequestBody student student){
        student saveddata = studentService.saveStudent(student);
        return new ResponseEntity<>(saveddata, HttpStatus.CREATED);
    }

    // READ - Get All students
    @GetMapping
    public ResponseEntity<List<student>> getAllStudents(){
        List<student> students = studentService.getAllStudents();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    // READ - Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<student> getStudentById(@PathVariable Long id){
        return studentService.getStudentById(id)
                .map(student -> new ResponseEntity<>(student, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // READ - Get student by email
    @GetMapping("/email/{email}")
    public ResponseEntity<student> getStudentByEmail(@PathVariable String email){
        return studentService.getStudentByEmail(email)
                .map(student -> new ResponseEntity<>(student, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // UPDATE - Update student
    @PutMapping("/{id}")
    public ResponseEntity<student> updateStudent(@PathVariable Long id, @RequestBody student student){
        try {
            student updatedstudent = studentService.updateStudent(id, student);
            return new ResponseEntity<>(updatedstudent, HttpStatus.OK);
        }catch (RuntimeException e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // DELETE - Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<student> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
