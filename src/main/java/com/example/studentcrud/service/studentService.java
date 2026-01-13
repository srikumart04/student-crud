package com.example.studentcrud.service;

import com.example.studentcrud.dto.studentRequest;
import com.example.studentcrud.dto.studentResponse;
import com.example.studentcrud.dto.studentResponse;
import com.example.studentcrud.exception.studentNotFoundException;
import com.example.studentcrud.kafka.studentProducer;
import com.example.studentcrud.model.student;
import com.example.studentcrud.repository.studentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class studentService {

    @Autowired
    private studentRepository repository;

    @Autowired
    private studentProducer producer;

    public studentResponse saveStudent(studentRequest request) {
        student s = new student();
        s.setName(request.name());
        s.setEmail(request.email());
        s.setAge(request.age());

        student saved = repository.save(s);
        producer.sendMessage("CREATED: " + saved.getName());

        return mapToResponse(saved);
    }

    public List<studentResponse> getAllStudents() {
        return repository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public studentResponse getStudentById(Long id) {
        student s = repository.findById(id)
                .orElseThrow(() -> new studentNotFoundException("Cannot Update. Student with ID " + id + " not found"));
        return mapToResponse(s);
    }

    public void deleteStudent(Long id) {
        if(!repository.existsById(id)) {
            throw new studentNotFoundException("Cannot delete. Student ID " + id + " not found");
        }
        repository.deleteById(id);
        producer.sendMessage("DELETED: ID " + id);
    }

    // Helper method to convert Entity to DTO
    private studentResponse mapToResponse(student s) {
        return new studentResponse(s.getId(), s.getName(), s.getEmail(), s.getAge());
    }
}