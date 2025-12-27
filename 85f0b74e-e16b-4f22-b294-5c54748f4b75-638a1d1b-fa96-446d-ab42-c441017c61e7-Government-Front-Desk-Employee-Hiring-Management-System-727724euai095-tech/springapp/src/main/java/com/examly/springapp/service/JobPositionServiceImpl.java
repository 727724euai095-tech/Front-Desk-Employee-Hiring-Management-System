package com.examly.springapp.service;

import com.examly.springapp.model.JobPosition;
import com.examly.springapp.repository.JobPositionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobPositionServiceImpl implements JobPositionService {
    
    @Autowired
    private JobPositionRepository jobPositionRepository;
    
    @Override
    public JobPosition addJobPosition(JobPosition jobPosition) {
        return jobPositionRepository.save(jobPosition);
    }
    
    @Override
    public List<JobPosition> getAllJobPositions() {
        return jobPositionRepository.findAll();
    }
    
    @Override
    public JobPosition getJobPositionById(Long id) {
        return jobPositionRepository.findById(id).orElse(null);
    }
    
    @Override
    public JobPosition updateJobPosition(Long id, JobPosition jobPosition) {
        if (jobPositionRepository.existsById(id)) {
            jobPosition.setPositionId(id);
            return jobPositionRepository.save(jobPosition);
        }
        return null;
    }
    
    @Override
    public List<JobPosition> searchJobPositions(String keyword) {
        return jobPositionRepository.findByKeyword(keyword);
    }
}