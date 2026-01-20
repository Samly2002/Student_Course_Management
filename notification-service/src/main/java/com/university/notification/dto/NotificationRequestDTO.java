package com.university.notification.dto;

public class NotificationRequestDTO {
    private Long studentId;
    private Long courseId;

    // Constructors, Getters and Setters
    public NotificationRequestDTO() {}

    public NotificationRequestDTO(Long studentId, Long courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
    }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
}