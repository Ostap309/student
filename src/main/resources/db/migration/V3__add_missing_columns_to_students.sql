ALTER TABLE students_schema.students
    ADD COLUMN IF NOT EXISTS email VARCHAR(255);

ALTER TABLE students_schema.students
    ADD COLUMN IF NOT EXISTS phone_number VARCHAR(255);