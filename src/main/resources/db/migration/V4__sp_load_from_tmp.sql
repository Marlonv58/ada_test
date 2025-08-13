USE ada_db;
DROP PROCEDURE IF EXISTS sp_load_from_tmp;
DELIMITER //
CREATE PROCEDURE sp_load_from_tmp()
BEGIN
  DECLARE done INT DEFAULT 0;

  DECLARE v_id_company BIGINT UNSIGNED;
  DECLARE v_codigo_company VARCHAR(50);
  DECLARE v_name_company VARCHAR(150);
  DECLARE v_desc_company VARCHAR(500);
  DECLARE v_app_id BIGINT UNSIGNED;
  DECLARE v_app_code VARCHAR(50);
  DECLARE v_app_name VARCHAR(150);
  DECLARE v_app_desc VARCHAR(500);
  DECLARE v_version_id BIGINT UNSIGNED;
  DECLARE v_version_label VARCHAR(50);
  DECLARE v_version_desc VARCHAR(500);
  DECLARE v_vc_id BIGINT UNSIGNED;
  DECLARE v_vc_desc VARCHAR(500);

  -- Cursor CTemporal que consulta toda la información de TMP_LLENAR_CAMPOS
  DECLARE CTemporal CURSOR FOR
    SELECT id_company, codigo_company, name_company, description_company,
           app_id, app_code, app_name, app_description,
           version_id, version_label, version_description,
           version_company_id, version_company_description
    FROM tmp_llenar_campos;

  DECLARE CONTINUE HANDLER FOR NOT FOUND SET done = 1;

  -- Iniciar transacción para garantizar consistencia
  START TRANSACTION;

  OPEN CTemporal;
  read_loop: LOOP
    FETCH CTemporal INTO v_id_company, v_codigo_company, v_name_company, v_desc_company,
                         v_app_id, v_app_code, v_app_name, v_app_desc,
                         v_version_id, v_version_label, v_version_desc,
                         v_vc_id, v_vc_desc;

    IF done = 1 THEN
      LEAVE read_loop;
    END IF;

    -- 1. Insertar en tabla COMPANY (natural key: codigo_company)
    INSERT INTO company (id_company, codigo_company, name_company, description_company)
    VALUES (v_id_company, v_codigo_company, v_name_company, v_desc_company)
    ON DUPLICATE KEY UPDATE
      name_company = VALUES(name_company),
      description_company = VALUES(description_company);

    -- Obtener el ID real de la compañía insertada/actualizada
    SET v_id_company = (SELECT id_company FROM company WHERE codigo_company = v_codigo_company);

    -- 2. Insertar en tabla APPLICATION (natural key: app_code)
    INSERT INTO application (app_id, app_code, app_name, app_description)
    VALUES (v_app_id, v_app_code, v_app_name, v_app_desc)
    ON DUPLICATE KEY UPDATE
      app_name = VALUES(app_name),
      app_description = VALUES(app_description);

    -- Obtener el ID real de la aplicación insertada/actualizada
    SET v_app_id = (SELECT app_id FROM application WHERE app_code = v_app_code);

    -- 3. Insertar en tabla APP_VERSION (relación 1:1 por app_id)
    INSERT INTO app_version (version_id, app_id, version_label, version_description)
    VALUES (v_version_id, v_app_id, v_version_label, v_version_desc)
    ON DUPLICATE KEY UPDATE
      version_label = VALUES(version_label),
      version_description = VALUES(version_description);

    -- Obtener el ID real de la versión insertada/actualizada
    SET v_version_id = (SELECT version_id FROM app_version WHERE app_id = v_app_id);

    -- 4. Insertar en tabla VERSION_COMPANY (relación 1:1 por company_id)
    INSERT INTO version_company (version_company_id, company_id, version_id, version_company_description)
    VALUES (v_vc_id, v_id_company, v_version_id, v_vc_desc)
    ON DUPLICATE KEY UPDATE
      version_id = VALUES(version_id),
      version_company_description = VALUES(version_company_description);

  END LOOP;

  CLOSE CTemporal;

  -- Confirmar transacción
  COMMIT;

END//
DELIMITER ;
