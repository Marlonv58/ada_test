USE ada_db;
CREATE TABLE IF NOT EXISTS tmp_llenar_campos (
                                                 id_company BIGINT UNSIGNED,
                                                 codigo_company VARCHAR(50),
    name_company   VARCHAR(150),
    description_company VARCHAR(500),
    app_id BIGINT UNSIGNED,
    app_code VARCHAR(50),
    app_name VARCHAR(150),
    app_description VARCHAR(500),
    version_id BIGINT UNSIGNED,
    version_label VARCHAR(50),
    version_description VARCHAR(500),
    version_company_id BIGINT UNSIGNED,
    version_company_description VARCHAR(500)
    ) ENGINE=InnoDB;
