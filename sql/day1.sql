-- Create table for support tickets.
CREATE TABLE tickets (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255)
);

-- Add fake ticket.
INSERT INTO tickets (title)
VALUES ('Cannot login');

-- Add another fake ticket.
INSERT INTO tickets (title)
VALUES ('Password reset request');

-- Display all tickets.
SELECT *
FROM tickets;
