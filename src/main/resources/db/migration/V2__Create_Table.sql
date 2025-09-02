-- Add auto-increment to the id column
ALTER TABLE employee ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY;