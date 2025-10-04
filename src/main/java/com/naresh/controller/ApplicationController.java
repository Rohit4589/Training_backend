package com.naresh.controller;

import com.naresh.model.Application;
import com.naresh.repo.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "http://localhost:3000")
public class ApplicationController {

    @Autowired
    private ApplicationRepository applicationRepository;

    // Use system temp dir or configurable path
    private final String uploadDir = System.getProperty("java.io.tmpdir") + File.separator + "uploads" + File.separator + "resumes";

    @PostMapping("/apply")
    public ResponseEntity<?> applyForJob(
            @RequestParam("applicantName") String applicantName,
            @RequestParam("applicantEmail") String applicantEmail,
            @RequestParam("jobTitle") String jobTitle,
            @RequestParam("resume") MultipartFile resumeFile) {

        if (resumeFile.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Resume file is required.");
        }

        try {
            // Clean and construct file path
            String fileName = System.currentTimeMillis() + "_" + StringUtils.cleanPath(resumeFile.getOriginalFilename());

            // Ensure upload directory exists
            File uploadPath = new File(uploadDir);
            if (!uploadPath.exists()) {
                uploadPath.mkdirs();
            }

            // Save the file
            File dest = new File(uploadPath, fileName);
            resumeFile.transferTo(dest);

            // Save metadata to DB
            Application application = new Application(
                    applicantName,
                    applicantEmail,
                    jobTitle,
                    fileName,
                    dest.getAbsolutePath()
            );
            applicationRepository.save(application);

            return ResponseEntity.ok("Application submitted successfully!");

        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Error saving application.");
        }
    }
}