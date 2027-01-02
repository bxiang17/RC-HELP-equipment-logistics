package io.github.bxiang17.equipment_logistics.loan;

import io.github.bxiang17.equipment_logistics.common.InvalidStateException;
import io.github.bxiang17.equipment_logistics.common.ResourceNotFoundException;
import io.github.bxiang17.equipment_logistics.equipment.Equipment;
import io.github.bxiang17.equipment_logistics.equipment.EquipmentRepository;
import io.github.bxiang17.equipment_logistics.equipment.EquipmentStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final EquipmentRepository equipmentRepository;

    public LoanService(LoanRepository loanRepository, EquipmentRepository equipmentRepository) {
        this.loanRepository = loanRepository;
        this.equipmentRepository = equipmentRepository;
    }

    @Transactional
    public LoanResponse checkout(CheckoutRequest request) {
        Equipment equipment = equipmentRepository.findById(request.equipmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Equipment %d not found".formatted(request.equipmentId())));

        if (equipment.getStatus() != EquipmentStatus.AVAILABLE) {
            throw new InvalidStateException(
                    "Equipment %d is currently %s and cannot be checked out"
                            .formatted(equipment.getId(), equipment.getStatus()));
        }

        equipment.setStatus(EquipmentStatus.CHECKED_OUT);
        // Flushing ensures the @Version UPDATE runs before returning
        equipmentRepository.saveAndFlush(equipment);

        Loan loan = new Loan(
                equipment,
                request.borrowerId(),
                request.volunteerId(),
                request.dueAt(),
                request.conditionNotes()
        );
        return LoanResponse.from(loanRepository.save(loan));
    }

    @Transactional
    public LoanResponse returnLoan(Long loanId, ReturnLoanRequest request) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Loan %d not found".formatted(loanId)));

        if (loan.getReturnedAt() != null) {
            throw new InvalidStateException("Loan %d has already been returned".formatted(loanId));
        }

        String notes = (request != null) ? request.conditionNotes() : null;
        loan.markReturned(notes);
        loan.getEquipment().setStatus(EquipmentStatus.RETURNED);

        return LoanResponse.from(loan);
    }

    @Transactional(readOnly = true)
    public List<LoanResponse> listActiveLoans() {
        return loanRepository.findByReturnedAtIsNull().stream()
                .map(LoanResponse::from)
                .toList();
    }
}