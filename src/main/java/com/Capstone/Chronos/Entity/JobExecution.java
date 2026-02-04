package com.Capstone.Chronos.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class JobExecution {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long executionId;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "JobId")
	private Job job;
	
	@Enumerated(EnumType.STRING)
	private ExecutionStatus execStatus;
	
	private String jenkinsJobName;
	
	private Integer jenkinsBuildNumber;
	
	private LocalDateTime startedAt;
	
	private LocalDateTime finishedAt;
	
	private String errorMessage;
	
	private int attempt;

	private Long jenkinsQueId;
	
	private LocalDateTime nextRetryTime;

	
	
	
	public JobExecution() {};
		
	public JobExecution(Long executionId, Job job, ExecutionStatus execStatus, String jenkinsJobName,
			Integer jenkinsBuildNumber, LocalDateTime startedAt, LocalDateTime finishedAt, String errorMessage) {
		super();
		this.executionId = executionId;
		this.job = job;
		this.execStatus = execStatus;
		this.jenkinsJobName = jenkinsJobName;
		this.jenkinsBuildNumber = jenkinsBuildNumber;
		this.startedAt = startedAt;
		this.finishedAt = finishedAt;
		this.errorMessage = errorMessage;
	}

	
	
	
	public LocalDateTime getNextRetryTime() {
		return nextRetryTime;
	}

	public void setNextRetryTime(LocalDateTime nextRetryTime) {
		this.nextRetryTime = nextRetryTime;
	}

	public Long getJenkinsQueId() {
		return jenkinsQueId;
	}

	public void setJenkinsQueId(Long jenkinsQueId) {
		this.jenkinsQueId = jenkinsQueId;
	}

	public Long getExecutionId() {
		return executionId;
	}

	public void setExecutionId(Long executionId) {
		this.executionId = executionId;
	}

	public Job getJob() {
		return job;
	}

	public void setJob(Job job) {
		this.job = job;
	}

	public ExecutionStatus getExecStatus() {
		return execStatus;
	}

	public void setExecStatus(ExecutionStatus execStatus) {
		this.execStatus = execStatus;
	}

	public String getJenkinsJobName() {
		return jenkinsJobName;
	}

	public void setJenkinsJobName(String jenkinsJobName) {
		this.jenkinsJobName = jenkinsJobName;
	}

	public Integer getJenkinsBuildNumber() {
		return jenkinsBuildNumber;
	}

	public void setJenkinsBuildNumber(Integer jenkinsBuildNumber) {
		this.jenkinsBuildNumber = jenkinsBuildNumber;
	}

	public LocalDateTime getStartedAt() {
		return startedAt;
	}

	public void setStartedAt(LocalDateTime startedAt) {
		this.startedAt = startedAt;
	}

	public LocalDateTime getFinishedAt() {
		return finishedAt;
	}

	public void setFinishedAt(LocalDateTime finishedAt) {
		this.finishedAt = finishedAt;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public int getAttempt() {
		return attempt;
	}

	public void setAttempt(int attempt) {
		this.attempt = attempt;
	}
	
	
	
	
}
