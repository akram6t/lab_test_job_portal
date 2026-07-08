package com.job_portal.services;

import java.util.List;

import org.springframework.stereotype.Service;
import com.job_portal.models.Company;
import com.job_portal.repositories.CompanyRepository;
import com.job_portal.utils.IndustryEnum;

@Service
public class CompanyService {

    CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public List<Company> getAll(){
        return companyRepository.findAll();
    }

    // findByIndustryAndLocation
    public List<Company> findByIndustryAndLocation(IndustryEnum companyIndustry, String location) {

        return companyRepository.findByIndustryAndLocation(companyIndustry, location);

    }

    /*
     * 8. Delete Company details
     * - Input : company id
     */

    public boolean deleteCompanyDetails(int id) {
        int affectedRow = companyRepository.deleteById(id);

        return affectedRow >= 1;
        
    }

}