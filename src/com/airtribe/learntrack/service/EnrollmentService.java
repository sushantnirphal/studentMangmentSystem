package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import java.util.List;

public class EnrollmentService {
    private EnrollmentRepository repo = new EnrollmentRepository();

    public void enroll(Student s, Course c) {
        repo.save(new Enrollment(s, c));
    }

    public List<Enrollment> getAllEnrollments() {
        return repo.findAll();
    }
}

