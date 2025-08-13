package com.Test.Ada.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "company")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entidad que representa una empresa en el sistema")
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_company")
    @Schema(description = "Identificador único de la empresa", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long idCompany;

    @NotBlank(message = "El código de la compañía es obligatorio")
    @Size(max = 50, message = "El código no puede exceder 50 caracteres")
    @Column(name = "codigo_company", unique = true, nullable = false)
    @Schema(description = "Código único de la empresa", example = "TECH001", required = true, maxLength = 50)
    private String codigoCompany;

    @NotBlank(message = "El nombre de la compañía es obligatorio")
    @Size(max = 150, message = "El nombre no puede exceder 150 caracteres")
    @Column(name = "name_company", nullable = false)
    @Schema(description = "Nombre completo de la empresa", example = "Tech Solutions Inc.", required = true, maxLength = 150)
    private String nameCompany;

    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    @Column(name = "description_company")
    @Schema(description = "Descripción detallada de la empresa", example = "Empresa especializada en soluciones tecnológicas", maxLength = 500)
    private String descriptionCompany;
}
