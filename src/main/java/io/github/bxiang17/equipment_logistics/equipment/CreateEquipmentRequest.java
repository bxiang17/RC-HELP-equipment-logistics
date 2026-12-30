package io.github.bxiang17.equipment_logistics.equipment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateEquipmentRequest(
        @NotBlank @Size(max = 64) String sku,
        @NotBlank @Size(max = 150) String name,
        @NotBlank @Size(max = 100) String category
) {}