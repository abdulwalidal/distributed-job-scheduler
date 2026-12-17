package com.jobscheduler.jobservice.repository;

import com.jobscheduler.jobservice.entity.Job;
import com.jobscheduler.jobservice.enums.JobStatus;
import com.jobscheduler.jobservice.enums.JobType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Repository
public interface JobRepository extends JpaRepository<Job, UUID> {

    List<Job> findByName(String name);

    List<Job> findByStatusAndScheduledAtLessThanEqual(JobStatus status, Instant scheduledAt);

    List<Job> findByStatusAndNextRetryAtLessThanEqual(
            JobStatus status, Instant nextRetryAt);

    List<Job> findByType(JobType type);

    List<Job> findByStatus(JobStatus status);

    @Modifying
    @Transactional
    @Query("UPDATE Job j SET j.status = :newStatus WHERE j.id = :jobId AND j.status = :currentStatus")
    int claimJob(
            @Param("jobId") UUID jobId,
            @Param("currentStatus") JobStatus currentStatus,
            @Param("newStatus") JobStatus newStatus
    );
}
