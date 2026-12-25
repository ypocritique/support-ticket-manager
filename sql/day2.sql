-- DAY 2: Customers and Tickets
-- This script assumes a fresh, empty PostgreSQL practice database.
 
-- A customer is uniquely identified by an ID.
CREATE TABLE customers (
 
    --  generates the ID automatically.
    id INT IDENTITY(1,1) PRIMARY KEY,
 
    -- Every customer must have a name.
    name VARCHAR(100) NOT NULL,
 
    -- Every customer must have an email.
    email VARCHAR(255) NOT NULL UNIQUE
);
 
-- Tickets belong to customers.
CREATE TABLE tickets (
 
    -- Unique ticket identifier.
    id INT IDENTITY(1,1) PRIMARY KEY,
 
    -- Every ticket needs a title.
    title VARCHAR(200) NOT NULL,
 
    -- Every ticket needs a description.
    description TEXT NOT NULL,
 
    -- A ticket must belong to an existing customer.
    customer_id INTEGER NOT NULL REFERENCES customers(id)
);
 
-- Create two customers using invented information.
INSERT INTO customers (name, email)
VALUES
    ('Zozo Roro', 'zozo.roro@example.com'),
    ('Bobo Momo', 'bobo.momo@example.com');
 
-- Create tickets for the customers.
-- In this fresh example, Alice has ID 1 and Bob has ID 2.
INSERT INTO tickets (title, description, customer_id)
VALUES
    ('Cannot login', 'Login page rejects password', 1),
    ('Password reset', 'Reset email was not received', 2);
 
-- Retrieve all customers.
SELECT *
FROM customers;
 
-- Retrieve all tickets.
SELECT *
FROM tickets;
 
-- Retrieve tickets belonging to Alice.
SELECT *
FROM tickets
WHERE customer_id = 1;
 
-- Combine ticket titles with customer names.
SELECT
    tickets.id,
    tickets.title,
    customers.name AS customer_name
FROM tickets
JOIN customers
    ON tickets.customer_id = customers.id
ORDER BY tickets.id;