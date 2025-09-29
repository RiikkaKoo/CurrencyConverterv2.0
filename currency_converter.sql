DROP DATABASE IF EXISTS currency_converter;

CREATE DATABASE currency_converter;

USE currency_converter;

CREATE TABLE currency (
id INT NOT NULL AUTO_INCREMENT,
abbreviation VARCHAR(50) NOT NULL,
name VARCHAR(50) NOT NULL,
rate DECIMAL(10, 6) NOT NULL,
PRIMARY KEY (id)
);

INSERT INTO currency (abbreviation, name, rate) VALUES
("EUR", "Euro", 1.0000),
("USD", "United States dollar", 0.8504),
("GBP", "British pound", 1.1459),
("JPY", "Japanese yen", 0.0057),
("KRW", "South Korean won", 0.0006),
("SEK", "Swedish krona", 0.0907),
("AUD", "Australian dollar", 0.5619),
("CHF", "Swiss franc", 1.0699);

DROP USER IF EXISTS 'appuser'@'localhost';

CREATE USER 'appuser'@'localhost' IDENTIFIED BY 'password';

GRANT SELECT, INSERT, UPDATE, DELETE ON currency_converter.* TO 'appuser'@'localhost';




