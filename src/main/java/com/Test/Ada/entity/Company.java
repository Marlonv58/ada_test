package com.Test.Ada.entity;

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
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_company")
    private Long idCompany;

    @NotBlank(message = "El código de la compañía es obligatorio")
    @Size(max = 50, message = "El código no puede exceder 50 caracteres")
    @Column(name = "codigo_company", unique = true, nullable = false)
    private String codigoCompany;

    @NotBlank(message = "El nombre de la compañía es obligatorio")
    @Size(max = 150, message = "El nombre no puede exceder 150 caracteres")
    @Column(name = "name_company", nullable = false)
    private String nameCompany;

    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    @Column(name = "description_company")
    private String descriptionCompany;
}
