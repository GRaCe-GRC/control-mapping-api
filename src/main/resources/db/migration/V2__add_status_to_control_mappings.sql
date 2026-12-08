ALTER TABLE control_mappings
    ADD COLUMN status text NOT NULL DEFAULT 'APPROVED',
    ADD CONSTRAINT control_mappings_status_check CHECK (status IN ('PENDING', 'APPROVED', 'REJECTED'));
