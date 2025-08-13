package com.Test.Ada.controller;

import com.Test.Ada.dto.CompanyAppVersionDto;
import com.Test.Ada.entity.Company;
import com.Test.Ada.service.CompanyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    @GetMapping
    public ResponseEntity<List<Company>> getAllCompanies() {
        List<Company> companies = companyService.findAll();
        return ResponseEntity.ok(companies);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompanyById(@PathVariable Long id) {
        return companyService.findById(id)
            .map(company -> ResponseEntity.ok(company))
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/codigo/{codigoCompany}")
    public ResponseEntity<Company> getCompanyByCode(@PathVariable String codigoCompany) {
        return companyService.findByCodigoCompany(codigoCompany)
            .map(company -> ResponseEntity.ok(company))
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Company> createCompany(@Valid @RequestBody Company company) {
        try {
            Company savedCompany = companyService.save(company);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedCompany);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Company> updateCompany(@PathVariable Long id, @Valid @RequestBody Company company) {
        try {
            Company updatedCompany = companyService.update(id, company);
            return ResponseEntity.ok(updatedCompany);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompany(@PathVariable Long id) {
        try {
            companyService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{codigoCompany}/app-version")
    public ResponseEntity<CompanyAppVersionDto> getCompanyAppVersion(@PathVariable String codigoCompany) {
        return companyService.getCompanyAppVersionByCode(codigoCompany)
            .map(dto -> ResponseEntity.ok(dto))
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/duplicates")
    public ResponseEntity<List<String>> findDuplicateCompanies() {
        List<String> duplicates = companyService.findDuplicateCompanies();
        return ResponseEntity.ok(duplicates);
    }

    @DeleteMapping("/duplicates")
    public ResponseEntity<String> removeDuplicateCompanies() {
        try {
            companyService.removeDuplicateCompanies();
            return ResponseEntity.ok("Duplicados eliminados exitosamente");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al eliminar duplicados: " + e.getMessage());
        }
    }
}
