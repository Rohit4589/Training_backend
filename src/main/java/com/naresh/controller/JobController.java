package com.naresh.controller;

import com.naresh.model.Jobs;
import com.naresh.repo.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:3000")
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    // Get all jobs
    @GetMapping
    public List<Jobs> getAllJobs() {
        return jobRepository.findAll();
    }

    // Get jobs by category
    @GetMapping("/category/{category}")
    public List<Jobs> getJobsByCategory(@PathVariable String category) {
        return jobRepository.findByCategoryIgnoreCase(category);
    }

    // Search by title (optional)
    @GetMapping("/search")
    public List<Jobs> searchByTitle(@RequestParam("title") String title) {
        return jobRepository.findByTitleContainingIgnoreCase(title);
    }

    // Get single job by id (optional)
    @GetMapping("/{id}")
    public Jobs getJobById(@PathVariable Long id) {
        return jobRepository.findById(id).orElse(null);
    }
}
