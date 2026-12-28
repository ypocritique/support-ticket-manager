-- DAY 5 SQL
-- Run against the existing Day 2 practice database.
-- Run the ALTER TABLE statements only once.

-- Add ticket status.
ALTER TABLE tickets
ADD status VARCHAR(20)        --  "ADD COLUMN status VARCHAR(20)" in PostgreSQL
NOT NULL DEFAULT 'OPEN';

-- Add ticket priority.
ALTER TABLE tickets
ADD priority VARCHAR(20)     -- "ADD COLUMN priority VARCHAR(20)" in PostgreSQL
NOT NULL DEFAULT 'MEDIUM';

-- Restrict status to recognized values.
ALTER TABLE tickets
ADD CONSTRAINT valid_ticket_status
CHECK (
    status IN (
        'OPEN',
        'IN_PROGRESS',
        'RESOLVED',
        'CLOSED'
    )
);

-- Restrict priority to recognized values.
ALTER TABLE tickets
ADD CONSTRAINT valid_ticket_priority
CHECK (
    priority IN (
        'LOW',
        'MEDIUM',
        'HIGH',
        'CRITICAL'
    )
);

-- Count tickets by status.
SELECT
    status,
    COUNT(*) AS ticket_count
FROM tickets
GROUP BY status
ORDER BY status;

-- Count tickets by priority.
SELECT
    priority,
    COUNT(*) AS ticket_count
FROM tickets
GROUP BY priority
ORDER BY ticket_count DESC;

-- Update one ticket.
UPDATE tickets
SET status = 'IN_PROGRESS'
WHERE id = 1;

-- Retrieve tickets sorted by priority.
SELECT
    id,
    title,
    priority,
    status
FROM tickets
ORDER BY
    CASE priority
        WHEN 'CRITICAL' THEN 4
        WHEN 'HIGH' THEN 3
        WHEN 'MEDIUM' THEN 2
        WHEN 'LOW' THEN 1
    END DESC,
    id ASC;

