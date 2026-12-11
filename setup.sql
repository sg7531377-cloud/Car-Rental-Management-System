CREATE DATABASE IF NOT EXISTS driveease;
USE driveease;

CREATE TABLE IF NOT EXISTS cars (
    car_id INT PRIMARY KEY,
    brand VARCHAR(50),
    model VARCHAR(50),
    rent_per_day DOUBLE,
    available BOOLEAN
);

CREATE TABLE IF NOT EXISTS rentals (
    rental_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100),
    car_id INT,
    days INT,
    total_amount DOUBLE,
    returned BOOLEAN DEFAULT FALSE
);

DROP PROCEDURE IF EXISTS get_rental_count;

DELIMITER //
CREATE PROCEDURE get_rental_count(OUT total_count INT)
BEGIN
    SELECT COUNT(*) INTO total_count FROM rentals;
END //
DELIMITER ;

-- Optional sample cars:
INSERT IGNORE INTO cars VALUES
(1, 'Maruti', 'Swift', 1500, TRUE),
(2, 'Hyundai', 'Creta', 2500, TRUE),
(3, 'Honda', 'City', 2000, TRUE);
