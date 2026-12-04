-- Usuário do MySQL usado pelo sistema LeiloesTDSat (classe conectaDAO).
-- Executar como root, depois de importar o uc11.sql.
CREATE USER IF NOT EXISTS 'leiloes'@'localhost' IDENTIFIED BY 'leiloes123';
GRANT SELECT, INSERT, UPDATE, DELETE ON uc11.* TO 'leiloes'@'localhost';
FLUSH PRIVILEGES;
