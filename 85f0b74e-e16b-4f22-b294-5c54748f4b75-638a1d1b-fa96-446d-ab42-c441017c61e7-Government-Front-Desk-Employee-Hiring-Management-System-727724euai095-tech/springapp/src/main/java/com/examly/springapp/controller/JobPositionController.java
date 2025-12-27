package com.examly.springapp.controller;

import com.examly.springapp.model.JobPosition;
import com.examly.springapp.service.JobPositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/job-positions")
public class JobPositionController {
    
    @Autowired
    private JobPositionService jobPositionService;
    
    @PostMapping
    public ResponseEntity<JobPosition> addJobPosition(@RequestBody JobPosition jobPosition) {
        JobPosition savedJobPosition = jobPositionService.addJobPosition(jobPosition);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedJobPosition);
    }
    
    @GetMapping
    public ResponseEntity<List<JobPosition>> getAllJobPositions() {
        List<JobPosition> jobPositions = jobPositionService.getAllJobPositions();
        return ResponseEntity.ok(jobPositions);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<JobPosition> getJobPositionById(@PathVariable Long id) {
        JobPosition jobPosition = jobPositionService.getJobPositionById(id);
        if (jobPosition != null) {
            return ResponseEntity.ok(jobPosition);
        }
        return ResponseEntity.notFound().build();
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<JobPosition> updateJobPosition(@PathVariable Long id, @RequestBody JobPosition jobPosition) {
        JobPosition updatedJobPosition = jobPositionService.updateJobPosition(id, jobPosition);
        if (updatedJobPosition != null) {
            return ResponseEntity.ok(updatedJobPosition);
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<JobPosition>> searchJobPositions(@PathVariable String keyword) {
        List<JobPosition> jobPositions = jobPositionService.searchJobPositions(keyword);
        return ResponseEntity.ok(jobPositions);
    }
}