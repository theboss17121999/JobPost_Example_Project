package com.example.JobApp;

import com.example.JobApp.Service.JobService;
import com.example.JobApp.model.JobPost;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class JobController {
    @Autowired
    private JobService service;
    @GetMapping("addjob")
    public String addJob(){
        return "addjob";
    }

    @PostMapping("handleForm")
    public String handleForm(@ModelAttribute("jobPost") JobPost jobPost){
        service.addJob(jobPost);
        return "success";
    }

    @GetMapping({"/","home"})
    public String home(){
        return "home";
    }

    @GetMapping("viewalljobs")
    public String allJobs(Model m){
        List<JobPost> jobs = service.getAllJobs();

        m.addAttribute("jobPosts",jobs);

        return "viewalljobs";
    }
}
