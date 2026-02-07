package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;
import java.util.List;

public class StudentService {
    private StudentRepository repo = new StudentRepository();

    public void addStudent(Student s) {
        repo.save(s);
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student getStudentById(int id) throws EntityNotFoundException {
        Student s = repo.findById(id);
        if (s == null) throw new EntityNotFoundException("Student not found.");
        return s;
    }
}

