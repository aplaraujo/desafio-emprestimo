package io.github.aplaraujo.desafio_emprestimo.controller;

import io.github.aplaraujo.desafio_emprestimo.business.service.LoanService;
import io.github.aplaraujo.desafio_emprestimo.controller.dto.CustomerLoanRequest;
import io.github.aplaraujo.desafio_emprestimo.controller.dto.CustomerLoanResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoanController {

    private final LoanService service;

    public LoanController(LoanService service) {
        this.service = service;
    }

    @PostMapping(value = "/customer-loans")
    public ResponseEntity<CustomerLoanResponse> customerLoans(@RequestBody @Valid CustomerLoanRequest loanRequest) {
        var loanResponse = service.checkLoanAvailability(loanRequest);
        return ResponseEntity.ok(loanResponse);
    }
}
