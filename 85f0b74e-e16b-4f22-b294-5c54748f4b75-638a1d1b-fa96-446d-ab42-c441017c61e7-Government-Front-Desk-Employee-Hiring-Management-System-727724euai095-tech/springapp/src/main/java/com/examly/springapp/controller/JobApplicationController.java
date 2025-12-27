package com.examly.springapp.controller;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.service.JobApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/job-applications")
public class JobApplicationController {
    
    @Autowired
    private JobApplicationService jobApplicationService;
    
    @PostMapping
    public ResponseEntity<?> createJobApplication(@RequestBody(required = false) JobApplication jobApplication) {
        if (jobApplication == null) {
            return ResponseEntity.badRequest().build();
        }
        JobApplication saved = jobApplicationService.addJobApplication(jobApplication);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<JobApplication>> getAllJobApplications() {
        List<JobApplication> applications = jobApplicationService.getAllJobApplications();
        if (applications.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return new ResponseEntity<>(applications, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<String> getJobApplicationById(@PathVariable Long id) {
        JobApplication application = jobApplicationService.getJobApplicationById(id);
        if (application == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Job application not found with id: " + id);
        }
        return ResponseEntity.ok().build();
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<JobApplication> updateJobApplication(@PathVariable Long id, @RequestBody JobApplication jobApplication) {
        JobApplication updated = jobApplicationService.updateJobApplication(id, jobApplication);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteJobApplication(@PathVariable Long id) {
        jobApplicationService.deleteJobApplication(id);
        return ResponseEntity.ok().build();
    }
}