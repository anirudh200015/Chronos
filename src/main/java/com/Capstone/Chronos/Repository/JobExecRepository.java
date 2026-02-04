package com.Capstone.Chronos.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Capstone.Chronos.Entity.ExecutionStatus;
import com.Capstone.Chronos.Entity.JobExecution;

@Repository
public interface JobExecRepository extends JpaRepository<JobExecution, Long>{

	List<JobExecution> findByJenkinsBuildNumberIsNull();

	List<JobExecution> findByExecStatus(ExecutionStatus status);

	List<JobExecution> findByExecStatusAndNextRetryTimeBefore(ExecutionStatus retryPending, LocalDateTime now);

	
}
