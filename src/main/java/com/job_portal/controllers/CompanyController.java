package com.job_portal.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.job_portal.models.Company;
import com.job_portal.services.CompanyService;
import com.job_portal.utils.IndustryEnum;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/company")
@RequiredArgsConstructor
public class CompanyController {
    private final CompanyService companyService;


    @GetMapping
    public ResponseEntity<?> getAllJobs(){
        List<Company> list = companyService.getAll();
        return ResponseEntity.ok(list);
    }

    // /{industry}/{location}
    @GetMapping("/{industry}/{location}")
    public ResponseEntity<?> findByIndustryAndLocation(
        @PathVariable String industry,
        @PathVariable String location
    ){

        List<Company> list = companyService.findByIndustryAndLocation(IndustryEnum.valueOf(industry), location);

        return ResponseEntity.ok(list);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id){

        boolean deleted = companyService.deleteCompanyDetails(Integer.parseInt(id));

        return ResponseEntity.ok(deleted);

    }

}