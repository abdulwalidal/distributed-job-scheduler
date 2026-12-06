package com.jobscheduler.jobservice.dto;

import com.jobscheduler.jobservice.enums.JobType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.Instant;

@Data
public class CreateJobRequest {

    @NotBlank
    private String name;
    @NotBlank
    private String payload;
    @NotNull
    private Instant scheduledAt;
    @NotNull
    private JobType type;

}
