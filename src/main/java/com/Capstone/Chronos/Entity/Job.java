package com.Capstone.Chronos.Entity;

import java.time.LocalDateTime;
import java.util.Map;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;



@Entity
public class Job {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long JobId;
	
	private String JobName;
	
	// metadata
	private String JenkinsJobName;
	
	@Enumerated(EnumType.STRING)
	private JobType Type;
	
	private String chronExpression;
	
	private LocalDateTime NextRunTime;
	
	@Enumerated(EnumType.STRING)
	private JobStatus status;
	
	private LocalDateTime CreatedAt;
	private int MaxRetries;
	
	
	//@JdbcTypeCode(JsonType.class)
	@Column(columnDefinition = "text")
	private String parameters;
	
	
	public Job() {};

	public Job(Long jobId, String jobName, String jenkinsJobName, JobType type, String chronExpression,
			LocalDateTime nextRunTime, JobStatus status, LocalDateTime createdAt) {
		super();
		JobId = jobId;
		JobName = jobName;
		JenkinsJobName = jenkinsJobName;
		Type = type;
		this.chronExpression = chronExpression;
		NextRunTime = nextRunTime;
		this.status = status;
		CreatedAt = createdAt;
	}

	
	public String getParameters() {
		return parameters;
	}

	public void setParameters(String parameters) {
		this.parameters = parameters;
	}

	public Long getJobId() {
		return JobId;
	}

	public void setJobId(Long jobId) {
		JobId = jobId;
	}

	public String getJobName() {
		return JobName;
	}

	public void setJobName(String jobName) {
		JobName = jobName;
	}

	public String getJenkinsJobName() {
		return JenkinsJobName;
	}

	public void setJenkinsJobName(String jenkinsJobName) {
		JenkinsJobName = jenkinsJobName;
	}

	public JobType getType() {
		return Type;
	}

	public void setType(JobType type) {
		Type = type;
	}

	public String getChronExpression() {
		return chronExpression;
	}

	public void setChronExpression(String chronExpression) {
		this.chronExpression = chronExpression;
	}

	public LocalDateTime getNextRunTime() {
		return NextRunTime;
	}

	public void setNextRunTime(LocalDateTime nextRunTime) {
		NextRunTime = nextRunTime;
	}

	public JobStatus getStatus() {
		return status;
	}

	public void setStatus(JobStatus status) {
		this.status = status;
	}

	public LocalDateTime getCreatedAt() {
		return CreatedAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		CreatedAt = createdAt;
	}

	public int getMaxRetries() {
		return MaxRetries;
	}

	public void setMaxRetries(int maxRetries) {
		MaxRetries = maxRetries;
	}
	
		
	
}
