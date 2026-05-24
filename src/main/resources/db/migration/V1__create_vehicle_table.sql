CREATE TABLE IF NOT EXISTS vehicles (
                                        id BIGSERIAL PRIMARY KEY,
                                        make VARCHAR(100) NOT NULL,
                                        model VARCHAR(100) NOT NULL,
                                        year INTEGER NOT NULL,
                                        license_plate VARCHAR(50) UNIQUE NOT NULL,
                                        status VARCHAR(50) NOT NULL
);