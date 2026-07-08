package com.job_portal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/*
    @RequestBody int company_id,
    @RequestBody String job_title,
    @RequestBody double salary
*/

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class updateSalaryDto {
    private int companyId;
    private String jobTitle;
    private Double salary;
}