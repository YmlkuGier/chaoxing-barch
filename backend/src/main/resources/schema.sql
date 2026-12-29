CREATE DATABASE chaoxing_barch;

USE chaoxing_barch;

CREATE TABLE IF NOT EXISTS base_template (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    file LONGBLOB NOT NULL,
    PRIMARY KEY (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE IF NOT EXISTS configuration (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    remark TEXT NULL,
    template_id BIGINT NOT NULL,
    account VARCHAR(255) NOT NULL,
    password VARCHAR(1024) NOT NULL,
    PRIMARY KEY (id),
    KEY idx_configuration_template_id (template_id),
    CONSTRAINT fk_configuration_template
        FOREIGN KEY (template_id) REFERENCES base_template (id)
        ON DELETE RESTRICT
        ON UPDATE RESTRICT
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;
