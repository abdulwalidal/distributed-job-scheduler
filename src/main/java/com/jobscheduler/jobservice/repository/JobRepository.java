package com.jobscheduler.jobservice.repository;

import com.jobscheduler.jobservice.entity.Job;
import com.jobscheduler.jobservice.enums.JobStatus;
import com.jobscheduler.jobservice.enums.JobType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface JobRepository extends JpaRepository<Job, UUID> {

    List<Job> findByName(String name);
    List<Job> findByStatus(JobStatus status);
    List<Job> findByType(JobType type);


}
