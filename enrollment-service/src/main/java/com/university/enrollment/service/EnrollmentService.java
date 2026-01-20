package com.university.enrollment.service;

import com.university.enrollment.dto.EnrollmentRequestDTO;
import com.university.enrollment.entity.Enrollment;
import com.university.enrollment.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private RestTemplate restTemplate;

    private final String STUDENT_SERVICE_URL = "http://localhost:8081/students";
    private final String COURSE_SERVICE_URL = "http://localhost:8082/courses";
    private final String NOTIFICATION_SERVICE_URL = "http://localhost:8085/notify/enrollment";

    public ResponseEntity<?> enrollStudent(EnrollmentRequestDTO request) {
        // Validate student exists
        ResponseEntity<Object> studentResponse = restTemplate.getForEntity(
                STUDENT_SERVICE_URL + "/" + request.getStudentId(), Object.class);

        if (!studentResponse.getStatusCode().is2xxSuccessful()) {
            return ResponseEntity.badRequest().body("Student not found with ID: " + request.getStudentId());
        }

        // Validate course exists
        ResponseEntity<Object> courseResponse = restTemplate.getForEntity(
                COURSE_SERVICE_URL + "/" + request.getCourseId(), Object.class);

        if (!courseResponse.getStatusCode().is2xxSuccessful()) {
            return ResponseEntity.badRequest().body("Course not found with ID: " + request.getCourseId());
        }

        // Create enrollment
        Enrollment enrollment = new Enrollment(request.getStudentId(), request.getCourseId());
        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);

        // Notify notification service
        restTemplate.postForObject(NOTIFICATION_SERVICE_URL, request, String.class);

        return ResponseEntity.ok(savedEnrollment);
    }

    public List<Enrollment> getEnrollmentsByStudentId(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }
}