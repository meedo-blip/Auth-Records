CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY,
    provider VARCHAR(255),
    providerAccountId VARCHAR(255),
    name VARCHAR(255),
    email VARCHAR(255),
    image VARCHAR(1024)
);