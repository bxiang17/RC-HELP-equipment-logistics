package io.github.bxiang17.equipment_logistics.equipment;

import java.time.Instant;

public record EquipmentResponse(
        Long id,
        String sku,
        String name,
        String category,
        EquipmentStatus status,
        Instant createdAt,
        Instant updatedAt
) {
    public static EquipmentResponse from(Equipment e) {
        return new EquipmentResponse(
                e.getId(), e.getSku(), e.getName(), e.getCategory(),
                e.getStatus(), e.getCreatedAt(), e.getUpdatedAt()
        );
    }
}