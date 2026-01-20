package com.university.notification.controller;

import com.university.notification.dto.NotificationRequestDTO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notify")
public class NotificationController {

    @PostMapping("/enrollment")
    public String notifyEnrollment(@RequestBody NotificationRequestDTO request) {
        String message = "Student " + request.getStudentId() + " enrolled into Course " + request.getCourseId();
        System.out.println(message);
        return message;
    }
}