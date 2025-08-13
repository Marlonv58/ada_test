package com.Test.Ada.controller;

import com.Test.Ada.dto.CompanyAppVersionDto;
import com.Test.Ada.entity.Company;
import com.Test.Ada.service.CompanyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
@Tag(name = "Empresas", description = "API para gestión de empresas")
public class CompanyController {

    private final CompanyService companyService;

    @GetMapping
    @Operation(summary = "Obtener todas las empresas", description = "Retorna una lista de todas las empresas registradas")
    @ApiResponse(responseCode = "200", description = "Lista de empresas obtenida exitosamente")
    public ResponseEntity<List<Company>> getAllCompanies() {
        List<Company> companies = companyService.findAll();
        return ResponseEntity.ok(companies);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener empresa por ID", description = "Retorna una empresa específica basada en su ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Empresa encontrada",
                    content = @Content(schema = @Schema(implementation = Company.class))),
        @ApiResponse(responseCode = "404", description = "Empresa no encontrada")
    })
    public ResponseEntity<Company> getCompanyById(
            @Parameter(description = "ID de la empresa a buscar", required = true)
            @PathVariable Long id) {
        return companyService.findById(id)
            .map(company -> ResponseEntity.ok(company))
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/codigo/{codigoCompany}")
    @Operation(summary = "Obtener empresa por código", description = "Retorna una empresa específica basada en su código único")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Empresa encontrada",
                    content = @Content(schema = @Schema(implementation = Company.class))),
        @ApiResponse(responseCode = "404", description = "Empresa no encontrada")
    })
    public ResponseEntity<Company> getCompanyByCode(
            @Parameter(description = "Código único de la empresa", required = true)
            @PathVariable String codigoCompany) {
        return companyService.findByCodigoCompany(codigoCompany)
            .map(company -> ResponseEntity.ok(company))
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear nueva empresa", description = "Crea una nueva empresa en el sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Empresa creada exitosamente",
                    content = @Content(schema = @Schema(implementation = Company.class))),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<Company> createCompany(
            @Parameter(description = "Datos de la empresa a crear", required = true)
            @Valid @RequestBody Company company) {
        try {
            Company savedCompany = companyService.save(company);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedCompany);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar empresa", description = "Actualiza los datos de una empresa existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Empresa actualizada exitosamente",
                    content = @Content(schema = @Schema(implementation = Company.class))),
        @ApiResponse(responseCode = "404", description = "Empresa no encontrada"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<Company> updateCompany(
            @Parameter(description = "ID de la empresa a actualizar", required = true)
            @PathVariable Long id,
            @Parameter(description = "Nuevos datos de la empresa", required = true)
            @Valid @RequestBody Company company) {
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
    @Operation(summary = "Eliminar empresa", description = "Elimina una empresa del sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Empresa eliminada exitosamente"),
        @ApiResponse(responseCode = "404", description = "Empresa no encontrada")
    })
    public ResponseEntity<Void> deleteCompany(
            @Parameter(description = "ID de la empresa a eliminar", required = true)
            @PathVariable Long id) {
        try {
            companyService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{codigoCompany}/app-version")
    @Operation(summary = "Obtener versión de la aplicación de la empresa", description = "Retorna la versión actual de la aplicación para una empresa específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Versión de la aplicación obtenida exitosamente",
                    content = @Content(schema = @Schema(implementation = CompanyAppVersionDto.class))),
        @ApiResponse(responseCode = "404", description = "Empresa no encontrada")
    })
    public ResponseEntity<CompanyAppVersionDto> getCompanyAppVersion(
            @Parameter(description = "Código único de la empresa", required = true)
            @PathVariable String codigoCompany) {
        return companyService.getCompanyAppVersionByCode(codigoCompany)
            .map(dto -> ResponseEntity.ok(dto))
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/duplicates")
    @Operation(summary = "Encontrar empresas duplicadas", description = "Retorna una lista de códigos de empresas que están duplicadas en el sistema")
    @ApiResponse(responseCode = "200", description = "Lista de empresas duplicadas obtenida exitosamente")
    public ResponseEntity<List<String>> findDuplicateCompanies() {
        List<String> duplicates = companyService.findDuplicateCompanies();
        return ResponseEntity.ok(duplicates);
    }

    @DeleteMapping("/duplicates")
    @Operation(summary = "Eliminar empresas duplicadas", description = "Elimina las empresas duplicadas del sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Duplicados eliminados exitosamente"),
        @ApiResponse(responseCode = "400", description = "Error al eliminar duplicados")
    })
    public ResponseEntity<String> removeDuplicateCompanies() {
        try {
            companyService.removeDuplicateCompanies();
            return ResponseEntity.ok("Duplicados eliminados exitosamente");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al eliminar duplicados: " + e.getMessage());
        }
    }
}
