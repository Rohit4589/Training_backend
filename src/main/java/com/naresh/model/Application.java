package com.naresh.model;

import jakarta.persistence.*;

@Entity
@Table(name = "applications")  // Explicit table name for Oracle
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    @Column(nullable = false, length = 100)
    private String applicantName;

    @Column(nullable = false, unique = true, length = 120)
    private String applicantEmail;

    @Column(nullable = false, length = 100)
    private String jobTitle;

    @Column(nullable = false)
    private String resumeFileName;

    @Column(nullable = false)
    private String resumeFilePath;

    // Default constructor
    public Application() {}

    // Parameterized constructor
    public Application(String applicantName, String applicantEmail, String jobTitle, String resumeFileName, String resumeFilePath) {
        this.applicantName = applicantName;
        this.applicantEmail = applicantEmail;
        this.jobTitle = jobTitle;
        this.resumeFileName = resumeFileName;
        this.resumeFilePath = resumeFilePath;
    }

    // Getters and Setters
    public Long getId() { return id; }

    public String getApplicantName() { return applicantName; }
    public void setApplicantName(String applicantName) { this.applicantName = applicantName; }

    public String getApplicantEmail() { return applicantEmail; }
    public void setApplicantEmail(String applicantEmail) { this.applicantEmail = applicantEmail; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public String getResumeFileName() { return resumeFileName; }
    public void setResumeFileName(String resumeFileName) { this.resumeFileName = resumeFileName; }

    public String getResumeFilePath() { return resumeFilePath; }
    public void setResumeFilePath(String resumeFilePath) { this.resumeFilePath = resumeFilePath; }
}
