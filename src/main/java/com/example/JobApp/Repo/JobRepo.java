package com.example.JobApp.Repo;

import com.example.JobApp.model.JobPost;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class JobRepo {
    List<JobPost> jobs = new ArrayList<>(Arrays.asList(
            new JobPost(
                    1,
                    "Java Developer",
                    "Develop and maintain Java-based applications",
                    3,
                    Arrays.asList("Java", "Spring Boot", "Hibernate")
            ),

            new JobPost(
                    2,
                    "Frontend Developer",
                    "Build responsive UI using modern frameworks",
                    2,
                    Arrays.asList("HTML", "CSS", "JavaScript", "React")
            ),

            new JobPost(
                    3,
                    "Backend Developer",
                    "Design REST APIs and handle server-side logic",
                    4,
                    Arrays.asList("Node.js", "Express", "MongoDB")
            ),

            new JobPost(
                    4,
                    "Full Stack Developer",
                    "Work on both frontend and backend systems",
                    5,
                    Arrays.asList("Java", "Spring Boot", "React", "MySQL")
            ),

            new JobPost(
                    5,
                    "DevOps Engineer",
                    "Manage CI/CD pipelines and cloud infrastructure",
                    3,
                    Arrays.asList("Docker", "Kubernetes", "AWS", "Jenkins")
            )
    ));

    public List<JobPost> getAllJobs(){
        return jobs;
    }

    public void addJob(JobPost job){
        jobs.add(job);
        System.out.println(jobs);
    }
}
