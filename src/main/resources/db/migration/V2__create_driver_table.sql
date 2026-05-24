CREATE TABLE IF NOT EXISTS drivers (
                                       id BIGSERIAL PRIMARY KEY,
                                       name VARCHAR(255) NOT NULL,
                                       license_number VARCHAR(255) NOT NULL UNIQUE,
                                       phone VARCHAR(50)
);