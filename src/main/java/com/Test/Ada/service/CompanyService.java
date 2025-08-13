package com.Test.Ada.service;

import com.Test.Ada.dto.CompanyAppVersionDto;
import com.Test.Ada.entity.Company;
import com.Test.Ada.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CompanyService {

    private final CompanyRepository companyRepository;

    @Transactional(readOnly = true)
    public List<Company> findAll() {
        return findAllDistinct();
    }

    @Transactional(readOnly = true)
    public List<Company> findAllDistinct() {
        List<Object[]> results = companyRepository.findAllDistinctCompanies();
        return results.stream()
            .map(result -> {
                Company company = new Company();
                company.setIdCompany(((Number) result[0]).longValue());
                company.setCodigoCompany((String) result[1]);
                company.setNameCompany((String) result[2]);
                company.setDescriptionCompany((String) result[3]);
                return company;
            })
            .toList();
    }

    @Transactional(readOnly = true)
    public List<CompanyAppVersionDto> getAllCompanyAppVersionsDistinct() {
        List<Object[]> results = companyRepository.findAllCompanyAppVersionsDistinct();
        return results.stream()
            .map(result -> new CompanyAppVersionDto(
                (String) result[0],
                (String) result[1],
                (String) result[2],
                (String) result[3]
            ))
            .distinct()
            .toList();
    }

    @Transactional(readOnly = true)
    public List<String> findDuplicateCompanies() {
        List<Object[]> results = companyRepository.findDuplicateCompaniesByName();
        return results.stream()
            .map(result -> "Compañía: " + result[0] + " - Duplicados: " + result[1])
            .toList();
    }

    @Transactional
    public void removeDuplicateCompanies() {
        companyRepository.removeDuplicateCompaniesByName();
    }

    @Transactional(readOnly = true)
    public Optional<Company> findById(Long id) {
        return companyRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Company> findByCodigoCompany(String codigoCompany) {
        return companyRepository.findByCodigoCompany(codigoCompany);
    }

    public Company save(Company company) {
        Optional<Company> existing = companyRepository.findByCodigoCompany(company.getCodigoCompany());
        if (existing.isPresent() && !existing.get().getIdCompany().equals(company.getIdCompany())) {
            throw new RuntimeException("Ya existe una compañía con el código: " + company.getCodigoCompany());
        }
        return companyRepository.save(company);
    }

    public Company update(Long id, Company company) {
        return companyRepository.findById(id)
            .map(existingCompany -> {
                existingCompany.setCodigoCompany(company.getCodigoCompany());
                existingCompany.setNameCompany(company.getNameCompany());
                existingCompany.setDescriptionCompany(company.getDescriptionCompany());
                return companyRepository.save(existingCompany);
            })
            .orElseThrow(() -> new RuntimeException("Compañía no encontrada con ID: " + id));
    }

    public void deleteById(Long id) {
        if (!companyRepository.existsById(id)) {
            throw new RuntimeException("Compañía no encontrada con ID: " + id);
        }
        companyRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Optional<CompanyAppVersionDto> getCompanyAppVersionByCode(String codigoCompany) {
        List<Object[]> results = companyRepository.findCompanyAppVersionByCodeNative(codigoCompany);

        if (results.isEmpty()) {
            return Optional.empty();
        }

        Object[] result = results.get(0);

        return Optional.of(new CompanyAppVersionDto(
            String.valueOf(result[0]),
            String.valueOf(result[1]),
            String.valueOf(result[2]),
            String.valueOf(result[3])
        ));
    }
}
