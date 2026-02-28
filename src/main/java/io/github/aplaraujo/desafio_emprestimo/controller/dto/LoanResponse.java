package io.github.aplaraujo.desafio_emprestimo.controller.dto;

import io.github.aplaraujo.desafio_emprestimo.infrastructure.entity.LoanType;

public record LoanResponse(LoanType loanType, Double interestRate) {
}
