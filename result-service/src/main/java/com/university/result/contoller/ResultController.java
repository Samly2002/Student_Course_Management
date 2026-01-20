package com.university.result.controller;

import com.university.result.dto.ResultRequestDTO;
import com.university.result.entity.Result;
import com.university.result.repository.ResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/results")
public class ResultController {

    @Autowired
    private ResultRepository resultRepository;

    @PostMapping
    public Result createResult(@RequestBody ResultRequestDTO request) {
        Result result = new Result(request.getStudentId(), request.getCourseId(), request.getGrade());
        return resultRepository.save(result);
    }

    @GetMapping("/student/{studentId}")
    public List<Result> getResultsByStudentId(@PathVariable Long studentId) {
        return resultRepository.findByStudentId(studentId);
    }
}