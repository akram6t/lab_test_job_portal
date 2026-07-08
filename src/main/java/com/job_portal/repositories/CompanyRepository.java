package com.job_portal.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.job_portal.models.Company;
import com.job_portal.utils.IndustryEnum;

public interface CompanyRepository extends JpaRepository<Company, Integer> {
    // 1
    List<Company> findByIndustryAndLocation(IndustryEnum industry, String location);

    /*
     * 8. Delete Company details
     * - Input : company id
     */
    // already present
    int deleteById(int id);

}
