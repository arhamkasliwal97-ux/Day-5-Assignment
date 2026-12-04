USE internship_db;
ALTER TABLE students ADD COLUMN IF NOT EXISTS email VARCHAR(100) NULL;
ALTER TABLE students ADD COLUMN IF NOT EXISTS marks DOUBLE NULL;
ALTER TABLE students MODIFY id INT NOT NULL AUTO_INCREMENT;

SET @email_index_exists = (
 SELECT COUNT(*) FROM information_schema.statistics
 WHERE table_schema = DATABASE() AND table_name = 'students'
 AND index_name = 'uq_students_email'
);
SET @sql = IF(@email_index_exists = 0,
 'ALTER TABLE students ADD CONSTRAINT uq_students_email UNIQUE (email)',
 'SELECT 1');
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

DROP PROCEDURE IF EXISTS getStudent;
DELIMITER //
CREATE PROCEDURE getStudent()
BEGIN
 SELECT * FROM students;
END //
DELIMITER ;

SELECT * FROM students;
