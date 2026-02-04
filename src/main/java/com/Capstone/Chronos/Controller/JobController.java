package com.Capstone.Chronos.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Capstone.Chronos.Entity.JobRequest;
import com.Capstone.Chronos.Entity.JobResponse;
import com.Capstone.Chronos.Service.JobService;

@RestController
public class JobController {

	@Autowired
	private JobService jobService;
	
	@PostMapping("/jobs")
	private JobResponse CreateJob(@RequestBody JobRequest Request) {
		
		return jobService.CreateJob(Request);
	}
	
	@GetMapping("/jobs/{id}")
	private JobResponse getJob(@PathVariable Long id) {
		
		return jobService.findJobById(id);
	}
}
