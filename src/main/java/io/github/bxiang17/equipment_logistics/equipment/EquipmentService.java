package io.github.bxiang17.equipment_logistics.equipment;

import io.github.bxiang17.equipment_logistics.common.DuplicateResourceException;
import io.github.bxiang17.equipment_logistics.common.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EquipmentService {

    private final EquipmentRepository repository;

    public EquipmentService(EquipmentRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public EquipmentResponse create(CreateEquipmentRequest request) {
        if (repository.existsBySku(request.sku())) {
            throw new DuplicateResourceException("Equipment with SKU '%s' already exists".formatted(request.sku()));
        }
        Equipment saved = repository.save(new Equipment(request.sku(), request.name(), request.category()));
        return EquipmentResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<EquipmentResponse> listAll(EquipmentStatus status) {
        List<Equipment> items = (status != null)
                ? repository.findByStatus(status)
                : repository.findAll();
        return items.stream().map(EquipmentResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public EquipmentResponse getById(Long id) {
        Equipment item = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Equipment %d not found".formatted(id)));
        return EquipmentResponse.from(item);
    }
}