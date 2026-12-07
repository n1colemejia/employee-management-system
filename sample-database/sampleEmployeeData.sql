-- ============================================================
-- Employee Management System: sample database
-- Creates the database, tables, and sample data.
-- ============================================================

CREATE DATABASE IF NOT EXISTS sampleEmployeeData;
USE sampleEmployeeData;

-- ------------------------------------------------------------
-- Drop tables if they already exist
-- ------------------------------------------------------------
DROP TABLE IF EXISTS demographics;
DROP TABLE IF EXISTS payroll;
DROP TABLE IF EXISTS employee_job_titles;
DROP TABLE IF EXISTS employee_division;
DROP TABLE IF EXISTS job_titles;
DROP TABLE IF EXISTS division;
DROP TABLE IF EXISTS employees;

-- ------------------------------------------------------------
-- Tables
-- ------------------------------------------------------------
CREATE TABLE employees (
  empID    INT NOT NULL AUTO_INCREMENT,
  Fname    VARCHAR(65)   NOT NULL,
  Lname    VARCHAR(65)   NOT NULL,
  email    VARCHAR(65)   NOT NULL,
  HireDate DATE,
  Salary   DECIMAL(10,2) NOT NULL,
  SSN      VARCHAR(12),
  PRIMARY KEY (empID)
);

CREATE TABLE job_titles (
  job_title_id INT NOT NULL,
  job_title    VARCHAR(125) NOT NULL,
  PRIMARY KEY (job_title_id)
);

CREATE TABLE division (
  ID           INT NOT NULL,
  Name         VARCHAR(100) DEFAULT NULL,
  city         VARCHAR(50)  NOT NULL,
  addressLine1 VARCHAR(50)  NOT NULL,
  addressLine2 VARCHAR(50)  DEFAULT NULL,
  state        VARCHAR(50)  DEFAULT NULL,
  country      VARCHAR(50)  NOT NULL,
  postalCode   VARCHAR(15)  NOT NULL,
  PRIMARY KEY (ID)
);

CREATE TABLE employee_job_titles (
  empID        INT NOT NULL,
  job_title_id INT NOT NULL,
  FOREIGN KEY (empID) REFERENCES employees(empID) ON DELETE CASCADE,
  FOREIGN KEY (job_title_id) REFERENCES job_titles(job_title_id)
);

CREATE TABLE employee_division (
  empID  INT NOT NULL,
  div_ID INT NOT NULL,
  FOREIGN KEY (empID) REFERENCES employees(empID) ON DELETE CASCADE,
  FOREIGN KEY (div_ID) REFERENCES division(ID)
);

CREATE TABLE payroll (
  payID       INT NOT NULL AUTO_INCREMENT,
  pay_date    DATE,
  earnings    DECIMAL(8,2),
  fed_tax     DECIMAL(7,2),
  fed_med     DECIMAL(7,2),
  fed_SS      DECIMAL(7,2),
  state_tax   DECIMAL(7,2),
  retire_401k DECIMAL(7,2),
  health_care DECIMAL(7,2),
  empID       INT,
  PRIMARY KEY (payID),
  FOREIGN KEY (empID) REFERENCES employees(empID) ON DELETE CASCADE
);

CREATE TABLE demographics (
  DOB                      VARCHAR(10) NOT NULL,
  mobile_phone             VARCHAR(15) DEFAULT NULL,
  emergency_contact        VARCHAR(50) DEFAULT NULL,
  emergency_contact_mobile VARCHAR(15) DEFAULT NULL,
  empID                    INT NOT NULL,
  UNIQUE (empID),
  FOREIGN KEY (empID) REFERENCES employees(empID) ON DELETE CASCADE
);

-- ------------------------------------------------------------
-- Insert data
-- ------------------------------------------------------------
INSERT INTO employees (empID, Fname, Lname, email, HireDate, Salary, SSN)
VALUES
(1, 'Snoopy',    'Beagle',  'Snoopy@example.com',     '2022-08-01', 45000.00, '111-11-1111'),
(2, 'Charlie',   'Brown',   'Charlie@example.com',    '2022-07-01', 48000.00, '111-22-1111'),
(3, 'Lucy',      'Doctor',  'Lucy@example.com',       '2022-07-03', 55000.00, '111-33-1111'),
(4, 'Pepermint', 'Patti',   'Peppermint@example.com', '2022-08-02', 98000.00, '111-44-1111'),
(5, 'Linus',     'Blanket', 'Linus@example.com',      '2022-09-01', 43000.00, '111-55-1111'),
(6, 'PigPin',    'Dusty',   'PigPin@example.com',     '2022-10-01', 33000.00, '111-66-1111');

INSERT INTO job_titles (job_title_id, job_title)
VALUES
(100, 'software manager'),
(101, 'software architect'),
(102, 'software engineer'),
(103, 'software developer'),
(200, 'marketing manager'),
(201, 'marketing associate'),
(202, 'marketing assistant'),
(900, 'Chief Exec. Officer'),
(901, 'Chief Finn. Officer'),
(902, 'Chief Info. Officer');

INSERT INTO division (ID, Name, city, addressLine1, addressLine2, state, country, postalCode)
VALUES
(0,   'HR',        'Atlanta', '1 Oaktree Road',   '', 'GA', 'USA', '30303'),
(1,   'Systems',   'Atlanta', '1 Peachtree Road', '', 'GA', 'USA', '30303'),
(2,   'Marketing', 'Atlanta', '1 Oaktree Road',   '', 'GA', 'USA', '30303'),
(999, 'C-Suite',   'Atlanta', '1 Oaktree Road',   '', 'GA', 'USA', '30303');

INSERT INTO employee_job_titles (empID, job_title_id)
VALUES (1, 902), (2, 900), (3, 901), (4, 200), (5, 101), (6, 201);

INSERT INTO employee_division (empID, div_ID)
VALUES (1, 999), (2, 1), (3, 999), (4, 2), (5, 1), (6, 2);

INSERT INTO payroll (pay_date, empID, earnings, fed_tax, fed_med, fed_SS, state_tax, retire_401k, health_care)
SELECT d.pay_date, e.empID,
       e.Salary/52.0,
       (e.Salary/52.0)*0.32,
       (e.Salary/52.0)*0.0145,
       (e.Salary/52.0)*0.062,
       (e.Salary/52.0)*0.12,
       (e.Salary/52.0)*0.004,
       (e.Salary/52.0)*0.031
FROM employees e
JOIN (SELECT '2025-01-31' AS pay_date
      UNION ALL SELECT '2025-02-28') d;

INSERT INTO payroll (pay_date, empID, earnings, fed_tax, fed_med, fed_SS, state_tax, retire_401k, health_care)
SELECT d.pay_date, e.empID,
       e.Salary/52.0,
       (e.Salary/52.0)*0.32,
       (e.Salary/52.0)*0.0145,
       (e.Salary/52.0)*0.062,
       (e.Salary/52.0)*0.12,
       (e.Salary/52.0)*0.004,
       (e.Salary/52.0)*0.031
FROM employees e
JOIN (SELECT '2024-11-30' AS pay_date
      UNION ALL SELECT '2024-12-31') d
WHERE e.empID = 1;

INSERT INTO demographics (empID, DOB, mobile_phone, emergency_contact, emergency_contact_mobile)
VALUES
(1, '01/02/00', '111-111-1111', 'Mother',   '000-000-0000'),
(2, '02/03/00', '111-111-1111', 'Father',   '000-000-0000'),
(3, '05/10/04', '111-111-1111', 'Grandma',  '000-000-0000'),
(4, '01/02/00', '111-111-1111', 'Grandpa',  '000-000-0000'),
(5, '06/15/10', '111-111-1111', 'Sally',    '000-000-0000'),
(6, '11/22/20', '111-111-1111', 'Jane Doe', '000-000-0000');
