ALTER TABLE equipment
    ADD COLUMN version BIGINT NOT NULL DEFAULT 0;

CREATE TABLE loans (
    id              BIGSERIAL PRIMARY KEY,
    equipment_id    BIGINT       NOT NULL REFERENCES equipment (id),
    borrower_id     VARCHAR(100) NOT NULL,
    volunteer_id    VARCHAR(100) NOT NULL,
    checked_out_at  TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    due_at          TIMESTAMPTZ  NOT NULL,
    returned_at     TIMESTAMPTZ,
    condition_notes TEXT
);

CREATE INDEX idx_loans_equipment_id ON loans (equipment_id);
CREATE INDEX idx_loans_borrower_id  ON loans (borrower_id);