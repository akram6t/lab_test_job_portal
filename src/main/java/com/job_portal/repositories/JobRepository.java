package com.job_portal.repositories;

import java.util.List;
import java.util.Optional;

import org.hibernate.sql.Update;
import org.springframework.data.jpa.repository.JpaRepository;

import com.job_portal.models.Job;
import com.job_portal.utils.IndustryEnum;
import com.job_portal.utils.JobType;

public interface JobRepository extends JpaRepository<Job, Integer> {
    List<Job> findByLocation(String location);


    int deleteByCompany_NameAndJobType(String companyName, JobType jobType);

    /*
     * 5. Update salaries of the job , posted by a specific company , for specific
     * job title
     * Input - company id , job title
     */
    List<Job> findByCompany_IdAndTitle(int companyId, String jobTitle);

    /*
     * 6. List all the jobs , from specific industry type & having minimum specified
     * salary.
     * Input - industry type , min salary
     */
    List<Job> findByCompany_IndustryAndSalaryGreaterThan(IndustryEnum companyIndustry, Double salary);

    /*
     * 7. Comany needs to update a job status to unavailable (position filled)
     * Input - company name & job title
     */
    List<Job> findByCompany_NameAndTitle(String companyName, String jobTitle);

}