CREATE TABLE IF NOT EXISTS students_schema.user_roles (
                                                          user_id BIGINT       NOT NULL,
                                                          role    VARCHAR(255) NOT NULL,
    CONSTRAINT fk_user_roles_user
    FOREIGN KEY (user_id)
    REFERENCES students_schema.users (id)
    ON DELETE CASCADE
    );
