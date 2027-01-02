-- DAY 6: Aggregate, updates, and deletes.
-- Run in a disposable PostgreSQL practice database.

-- Count tickets by status.
SELECT status, COUNT(*) AS ticket_count
FROM tickets
GROUP BY status
ORDER BY status;

-- Count tickets by priority.
SELECT priority, COUNT(*) AS ticket_count
FROM tickets
GROUP BY priority
ORDER BY priority;

-- Update a specific ticket.
UPDATE tickets
SET status = 'In Progress'
WHERE id = 1;

-- Verify the update.
SELECT id, title, status
FROM tickets
WHERE id = 1;

-- Delete a specific practice ticket.
DELETE FROM tickets
WHERE id = 2;

-- Verify the deletion.
SELECT id, title
FROM tickets
ORDER BY id;