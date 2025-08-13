CREATE DATABASE IF NOT EXISTS ada_db
  CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE ada_db;

CREATE TABLE company (
                         id_company BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
                         codigo_company VARCHAR(50)  NOT NULL,
                         name_company   VARCHAR(150) NOT NULL,
                         description_company VARCHAR(500),
                         PRIMARY KEY (id_company),
                         UNIQUE KEY uk_company_codigo (codigo_company)
) ENGINE=InnoDB;

CREATE TABLE application (
                             app_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
                             app_code VARCHAR(50)  NOT NULL,
                             app_name VARCHAR(150) NOT NULL,
                             app_description VARCHAR(500),
                             PRIMARY KEY (app_id),
                             UNIQUE KEY uk_application_code (app_code)
) ENGINE=InnoDB;

CREATE TABLE app_version (
                             version_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
                             app_id BIGINT UNSIGNED NOT NULL,
                             version_label VARCHAR(50) NOT NULL,
                             version_description VARCHAR(500),
                             PRIMARY KEY (version_id),
                             UNIQUE KEY uk_app_version_app (app_id),
                             CONSTRAINT fk_app_version_app
                                 FOREIGN KEY (app_id) REFERENCES application(app_id)
                                     ON UPDATE RESTRICT ON DELETE RESTRICT
) ENGINE=InnoDB;

CREATE TABLE version_company (
                                 version_company_id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
                                 company_id BIGINT UNSIGNED NOT NULL,
                                 version_id BIGINT UNSIGNED NOT NULL,
                                 version_company_description VARCHAR(500),
                                 PRIMARY KEY (version_company_id),
                                 UNIQUE KEY uk_vc_company (company_id),
                                 KEY idx_vc_version (version_id),
                                 CONSTRAINT fk_vc_company
                                     FOREIGN KEY (company_id) REFERENCES company(id_company)
                                         ON UPDATE RESTRICT ON DELETE RESTRICT,
                                 CONSTRAINT fk_vc_version
                                     FOREIGN KEY (version_id) REFERENCES app_version(version_id)
                                         ON UPDATE RESTRICT ON DELETE RESTRICT
) ENGINE=InnoDB;