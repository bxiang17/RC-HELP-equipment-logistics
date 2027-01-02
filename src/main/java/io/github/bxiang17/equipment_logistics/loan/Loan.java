package io.github.bxiang17.equipment_logistics.loan;

import io.github.bxiang17.equipment_logistics.equipment.Equipment;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "loans")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "equipment_id", nullable = false)
    private Equipment equipment;

    @Column(name = "borrower_id", nullable = false, length = 100)
    private String borrowerId;

    @Column(name = "volunteer_id", nullable = false, length = 100)
    private String volunteerId;

    @Column(name = "checked_out_at", nullable = false, updatable = false)
    private Instant checkedOutAt;

    @Column(name = "due_at", nullable = false)
    private Instant dueAt;

    @Column(name = "returned_at")
    private Instant returnedAt;

    @Column(name = "condition_notes")
    private String conditionNotes;

    protected Loan() {
        // Required by JPA
    }

    public Loan(Equipment equipment, String borrowerId, String volunteerId, Instant dueAt, String conditionNotes) {
        this.equipment = equipment;
        this.borrowerId = borrowerId;
        this.volunteerId = volunteerId;
        this.dueAt = dueAt;
        this.conditionNotes = conditionNotes;
    }

    @PrePersist
    void onCreate() {
        this.checkedOutAt = Instant.now();
    }

    public void markReturned(String returnNotes) {
        this.returnedAt = Instant.now();
        if (returnNotes != null && !returnNotes.isBlank()) {
            this.conditionNotes = returnNotes;
        }
    }

    public Long getId() { return id; }
    public Equipment getEquipment() { return equipment; }
    public String getBorrowerId() { return borrowerId; }
    public String getVolunteerId() { return volunteerId; }
    public Instant getCheckedOutAt() { return checkedOutAt; }
    public Instant getDueAt() { return dueAt; }
    public Instant getReturnedAt() { return returnedAt; }
    public String getConditionNotes() { return conditionNotes; }
}