package com.job_portal.models;

import java.time.LocalDateTime;

import javax.print.attribute.standard.JobState;

import com.job_portal.utils.JobStatus;
import com.job_portal.utils.JobType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tools.jackson.databind.annotation.EnumNaming;

/*
 -	id (Long, PK)  - auto increment
-	title 
-	description
-	salary
-	location
-	jobType (enum FULL_TIME / PART_TIME / CONTRACT)
-	postedDate
-   status (enum - AVAILABLE | UNAVAILABLE)
-	company (Many-to-One)
*/


@Entity
@Table(name = "jobs")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String title;
    private String description;
    private Double salary;
    private String location;
    @Column(name = "job_type")
    @Enumerated(EnumType.STRING)
    private JobType jobType =JobType.FULL_TIME;
    @Column(name = "posted_date")
    private LocalDateTime postedDate = LocalDateTime.now();
    @Enumerated(EnumType.STRING)
    private JobStatus status = JobStatus.AVAILABLE;
    // company (Many-to-One)
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    Company company;
}
