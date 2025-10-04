package com.naresh.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "jobs")
public class Jobs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String location;
    private LocalDate jobDate;

    private String category; // NEW

    public Jobs() {}

    // Updated constructor with category
    public Jobs(String title, String description, String location, LocalDate jobDate, String category) {
        this.title = title;
        this.description = description;
        this.location = location;
        this.jobDate = jobDate;
        this.category = category;
    }

    // Getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public LocalDate getJobDate() { return jobDate; }
    public void setJobDate(LocalDate jobDate) { this.jobDate = jobDate; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
