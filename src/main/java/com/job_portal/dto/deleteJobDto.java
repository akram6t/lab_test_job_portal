package com.job_portal.dto;

import com.job_portal.utils.JobType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class deleteJobDto {
    private JobType jobType;
    private String companyName;
}
