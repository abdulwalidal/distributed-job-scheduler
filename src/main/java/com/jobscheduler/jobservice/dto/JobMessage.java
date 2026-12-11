package com.jobscheduler.jobservice.dto;

import com.jobscheduler.jobservice.enums.JobType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobMessage {

    private UUID id;
    private String name;
    private String payload;
    private JobType type;

}
