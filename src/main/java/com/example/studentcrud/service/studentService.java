package com.example.studentcrud.service;

import com.example.studentcrud.model.student;
import com.example.studentcrud.repository.studentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class studentService {

    @Autowired
    private studentRepository studentRepository;

    // Create or Update Student
    public student saveStudent(student student) {
        return studentRepository.save(student);
    }

    // Get all Students
    public List<student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get Student by ID
    public Optional<student> getStudentById(Long id){
        return studentRepository.findById(id);
    }

    // Get Student by email
    public Optional<student> getStudentByEmail(String email){
        return studentRepository.findByEmail(email);
    }

    // Update Student
    public student updateStudent(Long id, student studentDetails){
        student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("student not found with id:" + id));

        student.setName(studentDetails.getName());
        student.setEmail(studentDetails.getEmail());
        student.setAge(studentDetails.getAge());

        return studentRepository.save(student);
    }

    // Delete student
    public void deleteStudent(Long id){
        studentRepository.deleteById(id);
    }
}
