package com.naresh.dataloader;

import com.naresh.model.Jobs;
import com.naresh.repo.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private JobRepository jobRepo;

    @Override
    public void run(String... args) throws Exception {
        jobRepo.save(new Jobs("Java Developer", "Spring Boot role", "Remote", LocalDate.now().minusDays(1), "Java"));
        jobRepo.save(new Jobs("Senior Java Developer", "Microservices and REST APIs", "New York", LocalDate.now().minusDays(2), "Java"));
        jobRepo.save(new Jobs("Backend Java Engineer", "Work with PostgreSQL & Hibernate", "Austin, TX", LocalDate.now().minusDays(3), "Java"));
        jobRepo.save(new Jobs("Full Stack Developer", "Java + React Developer", "San Jose", LocalDate.now().minusDays(2), "Java"));
        jobRepo.save(new Jobs("Junior Java Developer", "Entry-level backend dev", "Boston, MA", LocalDate.now().minusDays(5), "Java"));
        jobRepo.save(new Jobs("API Developer", "Design & test Java REST APIs", "Seattle", LocalDate.now().minusDays(1), "Java"));
        jobRepo.save(new Jobs("Cloud Java Developer", "Java + AWS Lambda", "Remote", LocalDate.now().minusDays(1), "Java"));
        jobRepo.save(new Jobs("Java DevOps Engineer", "CI/CD + Java services", "Denver", LocalDate.now().minusDays(4), "DevOps"));
        jobRepo.save(new Jobs("Java Software Engineer", "Spring Boot, Hibernate", "Chicago", LocalDate.now().minusDays(3), "Java"));
        jobRepo.save(new Jobs("Technical Lead - Java", "Lead Java team & architecture", "New York", LocalDate.now().minusDays(6), "Java"));
        jobRepo.save(new Jobs("Java Architect", "Design backend systems", "Washington, DC", LocalDate.now().minusWeeks(1), "Java"));
        jobRepo.save(new Jobs("Android Developer", "Java-based Android apps", "Los Angeles", LocalDate.now().minusDays(5), "Mobile"));
        jobRepo.save(new Jobs("Java Integration Engineer", "Integrate 3rd party APIs", "Remote", LocalDate.now().minusDays(2), "Java"));
        jobRepo.save(new Jobs("Java Trainer", "Train new devs on Java", "Hyderabad", LocalDate.now().minusDays(2), "Training"));
        jobRepo.save(new Jobs("Support Engineer", "Java-based system support", "Dallas", LocalDate.now().minusDays(3), "Support"));
        jobRepo.save(new Jobs("Java QA Engineer", "Test Java applications", "San Francisco", LocalDate.now().minusDays(1), "QA"));
        jobRepo.save(new Jobs("Java Security Engineer", "Secure backend services", "Remote", LocalDate.now().minusDays(4), "Security"));
        jobRepo.save(new Jobs("Microservices Engineer", "Java + Docker + Kubernetes", "Mumbai", LocalDate.now().minusDays(1), "Java"));
        jobRepo.save(new Jobs("Enterprise Java Developer", "J2EE + Oracle DB", "Bangalore", LocalDate.now().minusDays(2), "Java"));
        jobRepo.save(new Jobs("Java Intern", "Assist in backend development", "Chennai", LocalDate.now().minusDays(5), "Intern"));
    }
}
