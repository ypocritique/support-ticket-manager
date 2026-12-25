-- DAY 3: Basic SQL query practice
--
-- Assumes the Day 2 customers and tickets tables already exist in the practice database

-- 1. Retrieve every customer.
SELECT *
FROM customers;

-- 2. Retrieve only customer names.
SELECT name 
FROM customers;

-- 3. Find a specific customer.
select *
FROM customers
WHERE id = 1;

-- 4. Find tickets belonging to customer 1.
SELECT *
FROM tickets 
WHERE customer_id = 1;

-- 5. Search for tickets containing "login".
SELECT *
FROM tickets
WHERE title LIKE '%login%';

-- 6. Sort tickets alphabetically.
SELECT *
FROM tickets 
ORDER BY title ASC;

-- 7. Retrieve the first five tickets by ID.
SELECT TOP 5 *
FROM tickets 
ORDER BY id;

-- 8. Retrieve tickets with their customer names.
SELECT
    t.id,
    t.title,
    c.name AS customer_name
    FROM tickets AS t 
    JOIN customers AS c 
        ON t.customer_id = c.id 
    ORDER BY t.id;