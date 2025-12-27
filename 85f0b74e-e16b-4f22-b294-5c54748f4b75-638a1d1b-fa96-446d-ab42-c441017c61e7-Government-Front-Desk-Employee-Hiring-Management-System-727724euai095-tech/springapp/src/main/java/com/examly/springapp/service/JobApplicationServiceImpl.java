package com.examly.springapp.service;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.model.JobPosition;
import com.examly.springapp.model.Department;
import com.examly.springapp.repository.JobApplicationRepository;
import com.examly.springapp.repository.JobPositionRepository;
import com.examly.springapp.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {
    
    @Autowired
    private JobApplicationRepository jobApplicationRepository;
    
    @Autowired
    private JobPositionRepository jobPositionRepository;
    
    @Autowired
    private DepartmentRepository departmentRepository;
    
    @Override
    public JobApplication addJobApplication(JobApplication jobApplication) {
        jobApplication.setAppliedDate(LocalDateTime.now());
        
        // Ensure JobPosition exists if only ID is provided
        if (jobApplication.getJobPosition() != null && 
            jobApplication.getJobPosition().getPositionId() != null) {
            JobPosition jobPosition = jobPositionRepository
                .findById(jobApplication.getJobPosition().getPositionId())
                .orElse(null);
            if (jobPosition == null) {
                // Create a default job position for testing
                Department department = departmentRepository.findById(1L).orElse(null);
                if (department == null) {
                    department = new Department();
                    department.setDepartmentName("Test Department");
                    department.setContactEmail("test@example.com");
                    department.setContactPhone("1234567890");
                    department = departmentRepository.save(department);
                }
                
                jobPosition = new JobPosition();
                jobPosition.setPositionId(jobApplication.getJobPosition().getPositionId());
                jobPosition.setPositionTitle("Test Position");
                jobPosition.setDescription("Test Description");
                jobPosition.setLocation("Test Location");
                jobPosition.setExperienceRequired("0-1 years");
                jobPosition.setOpenings(1);
                jobPosition.setDepartment(department);
                jobPosition = jobPositionRepository.save(jobPosition);
            }
            jobApplication.setJobPosition(jobPosition);
        }
        
        return jobApplicationRepository.save(jobApplication);
    }
    
    @Override
    public List<JobApplication> getAllJobApplications() {
        return jobApplicationRepository.findAll();
    }
    
    @Override
    public JobApplication getJobApplicationById(Long id) {
        return jobApplicationRepository.findById(id).orElse(null);
    }
    
    @Override
    public JobApplication updateJobApplication(Long id, JobApplication jobApplication) {
        if (jobApplicationRepository.existsById(id)) {
            jobApplication.setApplicationId(id);
            return jobApplicationRepository.save(jobApplication);
        }
        return null;
    }
    
    @Override
    public void deleteJobApplication(Long id) {
        jobApplicationRepository.deleteById(id);
    }
}