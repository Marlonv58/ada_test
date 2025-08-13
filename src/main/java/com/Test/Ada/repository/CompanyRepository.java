package com.Test.Ada.repository;

import com.Test.Ada.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

    Optional<Company> findByCodigoCompany(String codigoCompany);

    @Query(nativeQuery = true, value = "SELECT codigo_company, name_company, app_name, version_label " +
            "FROM vw_company_app_version " +
            "WHERE codigo_company = :codigoCompany " +
            "LIMIT 1")
    List<Object[]> findCompanyAppVersionByCodeNative(@Param("codigoCompany") String codigoCompany);

    @Query(nativeQuery = true, value = "SELECT DISTINCT c.id_company, c.codigo_company, c.name_company, c.description_company " +
            "FROM company c " +
            "ORDER BY c.codigo_company")
    List<Object[]> findAllDistinctCompanies();

    @Query(nativeQuery = true, value = "SELECT DISTINCT codigo_company, name_company, app_name, version_label " +
            "FROM vw_company_app_version " +
            "ORDER BY codigo_company")
    List<Object[]> findAllCompanyAppVersionsDistinct();

    @Query(nativeQuery = true, value = "SELECT name_company, COUNT(*) as count " +
            "FROM company " +
            "GROUP BY name_company " +
            "HAVING COUNT(*) > 1")
    List<Object[]> findDuplicateCompaniesByName();

    @Query(nativeQuery = true, value = "DELETE c1 FROM company c1 " +
            "INNER JOIN company c2 " +
            "WHERE c1.id_company < c2.id_company " +
            "AND c1.name_company = c2.name_company")
    void removeDuplicateCompaniesByName();
}
