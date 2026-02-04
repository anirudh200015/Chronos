package com.Capstone.Chronos.Service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.Capstone.Chronos.Entity.JobExecution;
import com.Capstone.Chronos.Repository.JobExecRepository;

@Service
public class JenkinsService {

	@Autowired
	private WebClient  webClient;
	
	@Autowired
	private JobExecRepository execRepo;
	
	public void triggerJobWithParam(JobExecution execution , Map<String, String> params) {
		
		ResponseEntity<Void>response=webClient.post()
		//.uri("/job/{jobName}/build",execution.getJenkinsJobName())
		.uri(uriBuilder ->{
			uriBuilder
			.path("/job/{jobName}/buildWithParameters");
			params.forEach(uriBuilder::queryParam);
			return uriBuilder.build(execution.getJenkinsJobName());
			
		})
		.retrieve()
		.toBodilessEntity()
		.block();
		
		String location= response.getHeaders().getFirst("Location");
		
		Long queId= ExtractQueId(location);
		
		execution.setJenkinsQueId(queId);
		execRepo.save(execution);
		
	}

	public  Long ExtractQueId(String location) {
		// TODO Auto-generated method stub
		
		String[]parts = location.split("/");
		
		return Long.parseLong(parts[parts.length-1]); 
		

	}

	public void triggerJobWithOutParam(JobExecution execution) {
		// TODO Auto-generated method stub
		ResponseEntity<Void>response=webClient.post()
		//.uri("/job/{jobName}/build",execution.getJenkinsJobName())
		.uri("/job/{jobName}/build",execution.getJenkinsJobName())
		.retrieve()
		.toBodilessEntity()
		.block();
		
String location= response.getHeaders().getFirst("Location");
		
		Long queId= ExtractQueId(location);
		
		execution.setJenkinsQueId(queId);
		execRepo.save(execution);
	}
}