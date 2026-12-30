package io.github.bxiang17.equipment_logistics.equipment;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
    boolean existsBySku(String sku);
    List<Equipment> findByStatus(EquipmentStatus status);
}