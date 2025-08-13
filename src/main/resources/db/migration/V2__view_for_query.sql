USE ada_db;
CREATE OR REPLACE VIEW vw_company_app_version AS
SELECT
    c.codigo_company,
    c.name_company,
    a.app_name,
    v.version_label
FROM company c
         JOIN version_company vc ON vc.company_id = c.id_company
         JOIN app_version v      ON v.version_id   = vc.version_id
         JOIN application a      ON a.app_id       = v.app_id;