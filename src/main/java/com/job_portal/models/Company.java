package com.job_portal.models;

import java.sql.Date;
import java.time.LocalDateTime;

import com.job_portal.utils.IndustryEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "companies")


/*
 - id (Long - PK) - auto increment
 - name (unique)
 - email (unique)
 - location
 - industry (enum - Education , Pharmaceutical , Hospitality , Information Technology (IT)  Banking , Healthcare)
 - created on :  date
*/

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    @Column(unique = true)
    private String email;
    private String location;
    @Enumerated(EnumType.STRING)
    private IndustryEnum industry;
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}