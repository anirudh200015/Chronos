package com.Capstone.Chronos.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.Capstone.Chronos.Entity.BuildResponse;
import com.Capstone.Chronos.Entity.ExecutionStatus;
import com.Capstone.Chronos.Entity.Job;
import com.Capstone.Chronos.Entity.JobExecution;
import com.Capstone.Chronos.Entity.JobRequest;
import com.Capstone.Chronos.Entity.JobStatus;
import com.Capstone.Chronos.Entity.JobType;
import com.Capstone.Chronos.Entity.QueResponse;
import com.Capstone.Chronos.Repository.JobExecRepository;
import com.Capstone.Chronos.Repository.JobRepository;

import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



@Service
public class SchedulerService {
	
	@Autowired
	private WebClient  webClient;
	

	private static final Logger log =
            LoggerFactory.getLogger(Job.class);
	@Autowired
	public JobRepository jobRepo;
	@Autowired
	public JobService jobService;
	
	@Autowired
	public JobExecRepository jobExecRepo;
	
	@Autowired
	public JenkinsService jenkinsService;
	
	@Value("${job.retry.backoff-minutes}")
	private long backoffMinutes;
	
	
	
	@Scheduled(fixedDelay = 5000)   // Handle every 5 seconds 
	@Transactional
	public void ScanAndScheduledJobs() {
		
		LocalDateTime now= LocalDateTime.now();
		List<Job>toBeRunJobs= jobRepo.findDueJobs(now);
		
		for(Job job: toBeRunJobs) {
			handleJob(job);
		}
	
	}
	
	private void handleJob(Job job) {
		// TODO Auto-generated method stub
		
		JobExecution execution= new JobExecution();
		
		execution.setJob(job);
		execution.setAttempt(1);
		execution.setJenkinsJobName(job.getJenkinsJobName());
		execution.setExecStatus(ExecutionStatus.RUNNING);
		execution.setStartedAt(LocalDateTime.now());
		
		jobExecRepo.save(execution);
		
		
		JobRequest jobRequest=jobService.mapToRequest(job);
		
		if(job.getType()==JobType.ONE_TIME) {
			//job.setStatus(JobStatus.COMPLETED);
			job.setNextRunTime(null);
		}
		
		
		else {
			job.setNextRunTime(jobService.computeNextRunTime(jobRequest, LocalDateTime.now()));
			
			
		}
		
		jobRepo.save(job);
		
		if(jobRequest.getParam()!=null) {
			
			jenkinsService.triggerJobWithParam(execution,jobRequest.getParam());
		}
		
		else if(jobRequest.getParam()==null) {
			jenkinsService.triggerJobWithOutParam(execution);
		}
		
		log.info("Job {} is due and scheduled", job.getJobId());
		
	}

	@Scheduled(fixedDelay = 5000)
	@Transactional
	public void pollQueuedBuild() {
		
		List<JobExecution> executions= jobExecRepo.findByJenkinsBuildNumberIsNull();
		
		for(JobExecution execution:executions) {
			
			pollQue(execution);
		}
	}

	public  void pollQue(JobExecution execution) {
		// TODO Auto-generated method stub
		
		if(execution.getJenkinsQueId()==null) return;
			
		QueResponse response= webClient.get()
		.uri("/queue/item/{id}/api/json",
                execution.getJenkinsQueId())
				.retrieve()
				.bodyToMono(QueResponse.class)
				.block();
		
		
		if(response.getExecutable()!=null) {
			execution.setJenkinsBuildNumber(response.getExecutable().getNumber());
			jobExecRepo.save(execution);
		}
		
	}
	
	@Scheduled(fixedDelay = 5000)
	@Transactional
	public void pollRunningBuilds() {
		
		List<JobExecution> runningExecutions= jobExecRepo.findByExecStatus(ExecutionStatus.RUNNING);
		
		for(JobExecution execution: runningExecutions ){
			
			pollBuild(execution);
		}
	}
	
	@Transactional
	public  void pollBuild(JobExecution execution) {
		// TODO Auto-generated method stub
		
		if(execution.getJenkinsBuildNumber()==null) return;
		
		BuildResponse buildResponse=webClient.get()
		.uri("/job/{job}/{build}/api/json",
				execution.getJenkinsJobName(),
				execution.getJenkinsBuildNumber()
				)
		.retrieve()
		.bodyToMono(BuildResponse.class)
		.block();
		
		if(!buildResponse.isBuilding()) {
			if("SUCCESS".equals(buildResponse.getResult())) {
				execution.setExecStatus(ExecutionStatus.SUCCESS);
				Job job= execution.getJob();
				
				if(job.getType()==JobType.ONE_TIME) {
					
					job.setStatus(JobStatus.COMPLETED);
				}
				
				else {
					job.setStatus(JobStatus.ACTIVE);
				}
			}
			else {
				execution.setExecStatus(ExecutionStatus.FAILED);
				jobExecRepo.save(execution);
			//	execution.setAttempt(execution.getAttempt()+1);
				handleRetry(execution);
			}
			
			execution.setFinishedAt(LocalDateTime.now());
			jobExecRepo.save(execution);
			
			
			
		}
	}

	public  void handleRetry(JobExecution execution) {
		// TODO Auto-generated method stub
		
		log.info("Handling retry");
		Job job= execution.getJob();
		
		if(execution.getExecStatus()==ExecutionStatus.FAILED && execution.getAttempt()<job.getMaxRetries()) {
			execution.setExecStatus(ExecutionStatus.RETRY_PENDING);
			execution.setNextRetryTime(LocalDateTime.now().plusMinutes(backoffMinutes));
			
			log.info("Job {} is Failed and Rescheduled", job.getJobId());
		}
		
//		else if (execution.getAttempt()>=job.getMaxRetries()) {
//			execution.setExecStatus(ExecutionStatus.FAILED);
//			execution.setNextRetryTime(null);
//			execution.setFinishedAt(LocalDateTime.now());
//		}
		
		jobExecRepo.save(execution);
	}
	
	
	@Scheduled(fixedDelay = 5000)
	@Transactional
	public void retryFailedJob() {
		//System.out.println("Retry Failed Job");
		List<JobExecution> FailedExecutions= jobExecRepo.findByExecStatusAndNextRetryTimeBefore(ExecutionStatus.RETRY_PENDING, LocalDateTime.now());
		
		for(JobExecution execution: FailedExecutions) {
			
			retryLogic(execution);
			execution.setNextRetryTime(null);
			jobExecRepo.save(execution);
		}
		
	}

	public  void retryLogic(JobExecution execution) {
		// TODO Auto-generated method stub

		Job job= execution.getJob();
			
		
			JobExecution newExecution= new JobExecution();
			
			if (execution.getAttempt()>=job.getMaxRetries()) {
				newExecution.setExecStatus(ExecutionStatus.FAILED);
				newExecution.setJenkinsJobName(job.getJenkinsJobName());
				newExecution.setNextRetryTime(null);
				newExecution.setFinishedAt(LocalDateTime.now());
				newExecution.setJob(job);
				jobExecRepo.save(newExecution);
				job.setStatus(JobStatus.CANCELLED);
				jobRepo.save(job);
				log.info("Job {} is Failed as retry attempts are exhausted!! ", job.getJobId());
				return;
			 }
			
			System.out.println("Its coming to retry logic");
			newExecution.setJenkinsJobName(job.getJenkinsJobName());
			newExecution.setJob(job);
			newExecution.setExecStatus(ExecutionStatus.RUNNING);
			newExecution.setAttempt(execution.getAttempt()+1);
			newExecution.setNextRetryTime(LocalDateTime.now().plusMinutes(backoffMinutes));
			
			System.out.println("new Execution: "+execution.getAttempt()+1+"="+newExecution.getAttempt());
			
			newExecution.setStartedAt(LocalDateTime.now());
			
			jobExecRepo.save(newExecution);
			
			
			JobRequest jobRequest=jobService.mapToRequest(execution.getJob());
			
	      if(jobRequest.getParam()!=null) {
				
				jenkinsService.triggerJobWithParam(execution,jobRequest.getParam());
			}
			
			else if(jobRequest.getParam()==null) {
				jenkinsService.triggerJobWithOutParam(execution);
			}
			
			
			log.info("Retrying Job {} again", job.getJobId());
			
		
	}
	
	
	
	 
}
