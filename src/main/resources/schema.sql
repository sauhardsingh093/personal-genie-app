-- src/main/resources/schema.sql
-- SQL to create the 'belief' table for your Personal Genie app

-- Drop the table if it already exists to ensure a clean start for development
DROP TABLE IF EXISTS belief;

-- Create the 'belief' table
CREATE TABLE belief (
    id SERIAL PRIMARY KEY,              -- PostgreSQL specific: SERIAL creates an auto-incrementing integer primary key
    limiting_belief VARCHAR(1000),      -- Column for limiting beliefs, allowing up to 1000 characters
    empowering_belief VARCHAR(1000)     -- Column for empowering beliefs/affirmations, allowing up to 1000 characters
);

DROP TABLE IF EXISTS twoS_twoC_feelings;

CREATE TABLE twoS_twoC_feelings (id SERIAL PRIMARY KEY, current_feeling varchar(50) not null, preferred_feeling varchar(50) not null);

CREATE TABLE IF NOT EXISTS easy_buttons (
    id SERIAL PRIMARY KEY,
    feeling_name VARCHAR(255) NOT NULL,
    button_event TEXT NOT NULL
);