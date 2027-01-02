package io.github.bxiang17.equipment_logistics.loan;

import java.time.Instant;

public record LoanResponse(
        Long id,
        Long equipmentId,
        String equipmentSku,
        String borrowerId,
        String volunteerId,
        Instant checkedOutAt,
        Instant dueAt,
        Instant returnedAt,
        String conditionNotes
) {
    public static LoanResponse from(Loan loan) {
        return new LoanResponse(
                loan.getId(),
                loan.getEquipment().getId(),
                loan.getEquipment().getSku(),
                loan.getBorrowerId(),
                loan.getVolunteerId(),
                loan.getCheckedOutAt(),
                loan.getDueAt(),
                loan.getReturnedAt(),
                loan.getConditionNotes()
        );
    }
}