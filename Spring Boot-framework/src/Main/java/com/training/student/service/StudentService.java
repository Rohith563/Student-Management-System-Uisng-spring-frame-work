package com.training.student.service;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;
import java.util.List;

public class StudentService {
    private final StudentRepository repository;

    // Constructor injection: Spring supplies the repository object.
    public StudentService(StudentRepository repository) { this.repository = repository; }

    public void registerStudent(Student student) {
        validate(student);
        if (repository.findById(student.getId()).isPresent())
            throw new IllegalArgumentException("Student ID already exists.");
        repository.save(student);
    }
    public List<Student> getAllStudents() { return repository.findAll(); }
    public Student getStudent(int id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found: " + id));
    }
    public boolean updateStudent(Student student) { validate(student); return repository.update(student); }
    public boolean deleteStudent(int id) { return repository.deleteById(id); }

    private void validate(Student s) {
        if (s == null) throw new IllegalArgumentException("Student is required.");
        if (s.getFullName() == null || s.getFullName().trim().length() < 2)
            throw new IllegalArgumentException("Name must contain at least 2 characters.");
        if (s.getEmail() == null || !s.getEmail().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"))
            throw new IllegalArgumentException("Enter a valid email.");
        if (s.getCourse() == null || s.getCourse().trim().isEmpty())
            throw new IllegalArgumentException("Course is required.");
        if (s.getAge() < 16 || s.getAge() > 100)
            throw new IllegalArgumentException("Age must be between 16 and 100.");
    }
}
