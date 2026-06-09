
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE EXTENSION IF NOT EXISTS "pgcrypto";


 CREATE SCHEMA IF NOT EXISTS bank;

ALTER DATABASE bank_db SET timezone TO 'UTC';


 CREATE USER bank_app WITH PASSWORD 'app_password';
 GRANT CONNECT ON DATABASE bank_db TO bank_app;
 GRANT USAGE ON SCHEMA public TO bank_app;
 GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO bank_app;

\echo 'Database bank_db initialized successfully!'
\echo 'Connection: jdbc:postgresql://localhost:5432/bank_db'
\echo 'Username: postgres'
\echo 'Password: password'