package com.Capstone.Chronos.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import com.Capstone.Chronos.Entity.Job;

import jakarta.persistence.LockModeType;

@Repository
public interface JobRepository extends JpaRepository<Job, Long>{

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query(""" 
			Select j from Job j
			where 
			j.status='ACTIVE' and 
			j.NextRunTime<=:now
			"""
			)
	public List<Job> findDueJobs(@Param("now") LocalDateTime now); 
	
}
