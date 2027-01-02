package io.github.bxiang17.equipment_logistics.loan;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByBorrowerId(String borrowerId);
    List<Loan> findByReturnedAtIsNull();
}