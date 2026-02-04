package com.Capstone.Chronos.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.support.CronExpression;
import org.springframework.stereotype.Service;

import com.Capstone.Chronos.Entity.Job;
import com.Capstone.Chronos.Entity.JobRequest;
import com.Capstone.Chronos.Entity.JobResponse;
import com.Capstone.Chronos.Entity.JobStatus;
import com.Capstone.Chronos.Entity.JobType;
import com.Capstone.Chronos.Repository.JobRepository;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;



@Service
public class JobService {

	@Autowired
	private JobRepository jobRepo;
	
	ObjectMapper mapper = new ObjectMapper();

	public JobResponse CreateJob(JobRequest request) {
		// TODO Auto-generated method stub
		
		Job newJob= new Job();
		
		newJob.setJobName(request.getJobName());
		newJob.setJenkinsJobName(request.getJenkinsJobName());
		newJob.setType(request.getType());
		newJob.setChronExpression(request.getChronExpression());
		newJob.setMaxRetries(request.getMaxRetries());
		newJob.setStatus(JobStatus.ACTIVE);
		newJob.setCreatedAt(LocalDateTime.now());
		newJob.setParameters(mapper.writeValueAsString(request.getParam()));
		
		if(request.getType()==JobType.ONE_TIME) {
			newJob.setNextRunTime(request.getRunAt());
		}
		else {
			newJob.setNextRunTime(computeNextRunTime(request,LocalDateTime.now()));
		}
		
		jobRepo.save(newJob);
		
		
		return mapToResponse(newJob);
	}

	public JobResponse mapToResponse(Job newJob) {
		// TODO Auto-generated method stub
		JobResponse response= new JobResponse();
		response.setJobId(newJob.getJobId());
	    response.setJobName(newJob.getJobName());
	    response.setStatus(newJob.getStatus());
	    response.setNextRunTime(newJob.getNextRunTime());
	    return response;
		
		
	}
	
	
	public JobRequest mapToRequest(Job newJob) {
		
		Map<String, String> params =
			    mapper.readValue(newJob.getParameters(),
			        new TypeReference<Map<String, String>>() {});
		
		JobRequest newRequest= new JobRequest();
		newRequest.setChronExpression(newJob.getChronExpression());
		newRequest.setJenkinsJobName(newJob.getJenkinsJobName());
		newRequest.setJobName(newJob.getJobName());
		newRequest.setMaxRetries(newJob.getMaxRetries());
		newRequest.setType(newJob.getType());
		newRequest.setParam(params);
		
		return newRequest;
	}

	public LocalDateTime computeNextRunTime(JobRequest request, LocalDateTime now) {
		// TODO Auto-generated method stub
		
		CronExpression exp= CronExpression.parse(request.getChronExpression());
		return exp.next(now);
		
		
	}

	public JobResponse findJobById(Long id) {
		// TODO Auto-generated method stub
		Optional<Job> job= jobRepo.findById(id);
		if(job.isEmpty()) {
			return null;
		}
		
		return mapToResponse(job.get());
		
	
	}
}
