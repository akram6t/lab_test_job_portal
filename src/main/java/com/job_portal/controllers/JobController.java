package com.job_portal.controllers;

import com.job_portal.services.CompanyService;
import com.job_portal.services.JobService;
import com.job_portal.utils.IndustryEnum;
import com.job_portal.utils.JobType;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.RestController;

import com.job_portal.dto.JobDto;
import com.job_portal.dto.deleteJobDto;
import com.job_portal.dto.updateJobStatus;
import com.job_portal.dto.updateSalaryDto;
import com.job_portal.models.Job;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/job")
public class JobController {
    private final CompanyService companyService;
    private final JobService jobService;

    JobController(JobService jobService, CompanyService companyService) {
        this.jobService = jobService;
        this.companyService = companyService;
    }

    @GetMapping("/all")
    public ResponseEntity<?> all(){
        List<Job> list = jobService.getAllJobs();
        return ResponseEntity.ok(list);
    }

    // /jobs/?location=value
    @GetMapping
    public ResponseEntity<?> getAllByLocation(@RequestParam String location){

        return ResponseEntity.ok(jobService.findByLocation(location));

    }

    // /jobs
    @PostMapping
    public ResponseEntity<?> create(@RequestBody JobDto jobDto) {

        Job job = jobService.newJob(jobDto);

        return ResponseEntity.ok(job);
    }


    // /jobs
    @DeleteMapping
    public ResponseEntity<?> deleteJobByJobtypeAndCompanyName(@RequestBody deleteJobDto body){

        JobType jobType = body.getJobType();
        String companyName  = body.getCompanyName();

        boolean deleted = jobService.deleteJobByJobtypeAndCompanyName(jobType, companyName);


        return ResponseEntity.ok(deleted);
    }

    // /jobs
    @PutMapping
    public ResponseEntity<?> updateSalaryByCompanyIdAndJobTitle(@RequestBody updateSalaryDto body){

        int companyid = body.getCompanyId();
        String jobTitle = body.getJobTitle();
        Double salary = body.getSalary();

        List<Job> list = jobService.updateSalaryByCompanyIdAndJobTitle(companyid, jobTitle, salary);

        return ResponseEntity.ok(list);
    }

    // /jobs?industryType=value&minSalary=value
    @GetMapping("/byminsal")
    public ResponseEntity<?> getJobsByIndustryTypeAndMinSalary(
        @RequestParam String industryType, 
        @RequestParam String minSalary
    ){
        List<Job> list = jobService.getJobsByIndustryTypeAndMinSalary(IndustryEnum.valueOf(industryType), Double.parseDouble(minSalary));

        return ResponseEntity.ok(list);

    }

    // /jobs/update_status
    @PutMapping("/update_status")
    public ResponseEntity<?> updateJobStatusByCompanyNameAndJobTitle(@RequestBody updateJobStatus body){
        String companyName = body.getComapnyName();
        String jobTitle = body.getJobTitle();

        List<Job> list = jobService.updateJobStatusByCompanyNameAndJobTitle(companyName, jobTitle);

        return ResponseEntity.ok(list);

    }
    
}