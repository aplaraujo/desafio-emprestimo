package io.github.aplaraujo.desafio_emprestimo.infrastructure.entity;

import io.github.aplaraujo.desafio_emprestimo.infrastructure.exception.LoanNotAvailableException;

public class Loan {
    private Customer customer;

    public Loan(Customer customer) {
        this.customer = customer;
    }

    // Conceder o empréstimo pessoal se o salário do cliente for igual ou inferior a R$ 3000.
    // Conceder o empréstimo pessoal se o salário do cliente estiver entre R$ 3000 e R$ 5000, se o cliente tiver menos de 30 anos e residir em São Paulo (SP).
    public boolean isPersonalLoanAvailable() {
        return basicLoanAvailable();
    }

    public double getPersonalLoanInterestRate() {
        if (isPersonalLoanAvailable()) return 4.0;

        throw new LoanNotAvailableException();
    }

    // Conceder o empréstimo consignado se o salário do cliente for igual ou superior a R$ 5000.
    public boolean isConsignmentLoanAvailable() {
        return customer.isIncomeEqualOrHigherThan(5000.00);
    }

    public double getConsignmentLoanInterestRate() {
        if (isConsignmentLoanAvailable()) return 2.0;

        throw new LoanNotAvailableException();
    }

    // Conceder o empréstimo com garantia se o salário do cliente for igual ou inferior a R$ 3000.
    // Conceder o empréstimo com garantia se o salário do cliente estiver entre R$ 3000 e R$ 5000, se o cliente tiver menos de 30 anos e residir em São Paulo (SP).
    public boolean isGuaranteedLoanAvailable() {
        return basicLoanAvailable();
    }

    public double getGuaranteedLoanInterestRate() {
        if (isGuaranteedLoanAvailable()) return 3.0;

        throw new LoanNotAvailableException();
    }

    private boolean basicLoanAvailable() {
        if (customer.isIncomeEqualOrLowerThan(3000.0)) return true;

        return customer.isIncomeBetween(3000.00, 5000.00) && customer.isAgeLowerThan(30) && customer.isFromLocation("SP");
    }
}
