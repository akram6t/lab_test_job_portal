package com.job_portal.dto;

import com.job_portal.utils.JobType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// company id , title , description ,salary,location, jobType


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobDto {

    private int companyId;
    private String title;
    private String description;
    private Double salary;
    private String location;
    private JobType jobType;
}
