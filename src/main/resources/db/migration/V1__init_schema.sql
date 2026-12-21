CREATE TABLE users (
                       id          BIGSERIAL PRIMARY KEY,
                       email       VARCHAR(255) NOT NULL UNIQUE,
                       password    VARCHAR(255) NOT NULL
);

CREATE TABLE users_roles (
                             user_id     BIGINT NOT NULL REFERENCES users (id) ON DELETE CASCADE,
                             roles       VARCHAR(255) NOT NULL,
                             PRIMARY KEY (user_id, roles)
);

CREATE TABLE students (
                          id          BIGSERIAL PRIMARY KEY,
                          name        VARCHAR(255),
                          surname     VARCHAR(255)
);