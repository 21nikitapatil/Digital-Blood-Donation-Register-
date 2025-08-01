CREATE DATABASE IF NOT EXISTS blood_register;
USE blood_register;

CREATE TABLE donors (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    blood_group VARCHAR(5),
    contact VARCHAR(15),
    location VARCHAR(100)
);

CREATE TABLE requests (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    blood_group VARCHAR(5),
    contact VARCHAR(15),
    location VARCHAR(100),
    request_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);