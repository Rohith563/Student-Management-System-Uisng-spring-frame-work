package com.training.student.repository;

import com.training.student.model.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryStudentRepository implements StudentRepository {
    private final List<Student> students = new ArrayList<>();

    @Override public void save(Student student) { students.add(student); }
    @Override public List<Student> findAll() { return new ArrayList<>(students); }
    @Override public Optional<Student> findById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst();
    }
    @Override public boolean update(Student updated) {
        Optional<Student> found = findById(updated.getId());
        if (!found.isPresent()) return false;
        Student current = found.get();
        current.setFullName(updated.getFullName());
        current.setEmail(updated.getEmail());
        current.setCourse(updated.getCourse());
        current.setAge(updated.getAge());
        return true;
    }
    @Override public boolean deleteById(int id) {
        return students.removeIf(s -> s.getId() == id);
    }
}
