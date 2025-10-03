CREATE TABLE IF NOT EXISTS users (
    id SERIAL PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT now()
);

INSERT INTO users (email, first_name, last_name) VALUES
    ('admin@example.com', 'Admin', 'User'),
    ('john.doe@example.com', 'John', 'Doe');