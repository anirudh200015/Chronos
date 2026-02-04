package com.Capstone.Chronos.Entity;

import java.time.LocalDateTime;

public class JobResponse {

	private Long JobId;
	
	private String JobName;
	private JobStatus status;
	
	private LocalDateTime NextRunTime;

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

	public JobStatus getStatus() {
		return status;
	}

	public void setStatus(JobStatus status) {
		this.status = status;
	}

	public LocalDateTime getNextRunTime() {
		return NextRunTime;
	}

	public void setNextRunTime(LocalDateTime nextRunTime) {
		NextRunTime = nextRunTime;
	}
	
	
}
