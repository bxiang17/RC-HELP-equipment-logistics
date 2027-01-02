package io.github.bxiang17.equipment_logistics.loan;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public record CheckoutRequest(
        @NotNull Long equipmentId,
        @NotBlank String borrowerId,
        @NotBlank String volunteerId,
        @NotNull @Future Instant dueAt,
        String conditionNotes
) {}