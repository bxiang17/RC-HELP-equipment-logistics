package io.github.bxiang17.equipment_logistics.loan;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/checkout")
    @ResponseStatus(HttpStatus.CREATED)
    public LoanResponse checkout(@Valid @RequestBody CheckoutRequest request) {
        return loanService.checkout(request);
    }

    @PostMapping("/{id}/return")
    public LoanResponse returnLoan(
            @PathVariable Long id,
            @RequestBody(required = false) ReturnLoanRequest request
    ) {
        return loanService.returnLoan(id, request);
    }

    @GetMapping("/active")
    public List<LoanResponse> listActive() {
        return loanService.listActiveLoans();
    }
}