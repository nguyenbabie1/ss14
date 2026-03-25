CREATE DATABASE IF NOT EXISTS bank_db;
USE bank_db;

-- 1) Tao bang tai khoan
CREATE TABLE IF NOT EXISTS Accounts (
    AccountId VARCHAR(10) PRIMARY KEY,
    FullName VARCHAR(50),
    Balance DECIMAL(18,2)
);

-- 2) Chen du lieu mau
INSERT INTO Accounts (AccountId, FullName, Balance)
VALUES
('ACC01', 'Nguyen Van A', 5000),
('ACC02', 'Tran Thi B', 2000)
ON DUPLICATE KEY UPDATE
    FullName = VALUES(FullName),
    Balance = VALUES(Balance);

-- 3) Tao Procedure cap nhat so du (CallableStatement)
DROP PROCEDURE IF EXISTS sp_UpdateBalance;

DELIMITER //
CREATE PROCEDURE sp_UpdateBalance (
    IN p_Id VARCHAR(10),
    IN p_Amount DECIMAL(18,2)
)
BEGIN
    UPDATE Accounts
    SET Balance = Balance + p_Amount
    WHERE AccountId = p_Id;
END //
DELIMITER ;
