package com.Capstone.Chronos.Entity;

import java.time.LocalDateTime;
import java.util.Map;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class JobRequest {

		private String JobName;
	// metadata
		private String JenkinsJobName;
		
		@Enumerated(EnumType.STRING)
		private JobType Type;
		
		private String chronExpression;  // for recurring events 
		private LocalDateTime runAt;  // For single run
		
		private int MaxRetries;
		
		private Map<String,String> param; // optional 
		
			
		
	
		public Map<String, String> getParam() {
			return param;
		}

		public void setParam(Map<String, String> param) {
			this.param = param;
		}

		public LocalDateTime getRunAt() {
			return runAt;
		}

		public void setRunAt(LocalDateTime runAt) {
			this.runAt = runAt;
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

		public int getMaxRetries() {
			return MaxRetries;
		}

		public void setMaxRetries(int maxRetries) {
			MaxRetries = maxRetries;
		}
		
		
		
	
}
