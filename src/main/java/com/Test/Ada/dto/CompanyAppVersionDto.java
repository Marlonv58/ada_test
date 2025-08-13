package com.Test.Ada.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyAppVersionDto {
    private String codigoCompany;
    private String nameCompany;
    private String appName;
    private String version;
}
