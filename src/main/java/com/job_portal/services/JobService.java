package com.job_portal.services;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job_portal.dto.JobDto;
import com.job_portal.models.Company;
import com.job_portal.models.Job;
import com.job_portal.repositories.CompanyRepository;
import com.job_portal.repositories.JobRepository;
import com.job_portal.utils.IndustryEnum;
import com.job_portal.utils.JobStatus;
import com.job_portal.utils.JobType;

import jakarta.transaction.Transactional;

@Service
public class JobService {

    private final ModelMapper modelMapper;
    private final JobRepository jobRepository;
    private final CompanyRepository companyRepository;

    public JobService(JobRepository jobRepository, CompanyRepository companyRepository, ModelMapper modelMapper) {
        this.jobRepository = jobRepository;
        this.companyRepository = companyRepository;
        this.modelMapper = modelMapper;
    }

    public List<Job> getAllJobs(){
        return jobRepository.findAll();
    }

    public List<Job> findByLocation(String location) {
        return jobRepository.findByLocation(location);
    }

    /*
     * 2. Post new job opening
     * Payload
     * company id , title , description ,salary,location, jobType
     */

    public Job newJob(JobDto jobDto) {
        Company getCompany = companyRepository.findById(jobDto.getCompanyId()).orElse(null);

        if (getCompany == null) {
            throw new RuntimeException("company not found");
        }

        Job newJob = modelMapper.map(jobDto, Job.class);
        newJob.setCompany(getCompany);

        Job savedJob = jobRepository.save(newJob);

        return savedJob;

    }

    /*
     * 4. Delete all jobs of the specified job type , of specified company
     * Input - job type , company name
     */

    @Transactional
    public boolean deleteJobByJobtypeAndCompanyName(JobType jobType, String companyName) {

        int affectedRow = jobRepository.deleteByCompany_NameAndJobType(companyName, jobType);

        return affectedRow >= 1;

    }

    /*
     * 5. Update salaries of the job , posted by a specific company , for specific
     * job title
     * Input - company id , job title
     */

    public List<Job> updateSalaryByCompanyIdAndJobTitle(int companyId, String jobTitle, double salary) {

        List<Job> existingJobs = jobRepository.findByCompany_IdAndTitle(companyId, jobTitle);

        for (Job j : existingJobs) {
            j.setSalary(salary);
        }

        List<Job> updatedJobs = jobRepository.saveAll(existingJobs);

        return updatedJobs;
    }

    /*
     * [YES] 6. List all the jobs , from specific industry type & having minimum
     * specified salary.
     * Input - industry type , min salary
     */

    public List<Job> getJobsByIndustryTypeAndMinSalary(IndustryEnum companyIndustry, double minSal) {
        return jobRepository.findByCompany_IndustryAndSalaryGreaterThan(companyIndustry, minSal);
    }

    /*
     * 7. Comany needs to update a job status to unavailable (position filled)
     * Input - company name & job title
    */

    public List<Job> updateJobStatusByCompanyNameAndJobTitle(String companyName, String jobTitle){

        List<Job> existingJobs = jobRepository.findByCompany_NameAndTitle(companyName, jobTitle);

        for(Job j : existingJobs){
            j.setStatus(JobStatus.UNAVAILABLE);
        }

        List<Job> updatedJobs = jobRepository.saveAll(existingJobs);

        return updatedJobs;

    }
    
}