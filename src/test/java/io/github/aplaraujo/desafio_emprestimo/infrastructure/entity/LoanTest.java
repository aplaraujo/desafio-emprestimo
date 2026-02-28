package io.github.aplaraujo.desafio_emprestimo.infrastructure.entity;

import io.github.aplaraujo.desafio_emprestimo.infrastructure.exception.LoanNotAvailableException;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class LoanTest {
    @Mock
    private Customer customer;

    @InjectMocks
    private Loan loan;

    @Nested
    class isPersonalLoanAvailable {
        @Test
        public void shouldBeAvailableWhenIncomeIsEqualOrLessThan3k() {
            // Given
            doReturn(true).when(customer).isIncomeEqualOrLowerThan(3000.0);

            // Then
            assertTrue(loan.isPersonalLoanAvailable());
        }

        @Test
        public void shouldBeAvailableWhenIncomeIsBetween3kAnd5kAndAgeIsLessThan30AndLocationIsSP() {
            // Given
            doReturn(false).when(customer).isIncomeEqualOrLowerThan(3000.0);
            doReturn(true).when(customer).isIncomeBetween(3000.0, 5000.0);
            doReturn(true).when(customer).isAgeLowerThan(30);
            doReturn(true).when(customer).isFromLocation("SP");

            // Then
            assertTrue(loan.isPersonalLoanAvailable());
        }
    }

    @Nested
    class isGuaranteedLoanAvailable {
        @Test
        public void shouldBeAvailableWhenIncomeIsEqualOrLessThan3k() {
            // Given
            doReturn(true).when(customer).isIncomeEqualOrLowerThan(3000.0);

            // Then
            assertTrue(loan.isGuaranteedLoanAvailable());
        }

        @Test
        public void shouldBeAvailableWhenIncomeIsBetween3kAnd5kAndAgeIsLessThan30AndLocationIsSP() {
            // Given
            doReturn(false).when(customer).isIncomeEqualOrLowerThan(3000.0);
            doReturn(true).when(customer).isIncomeBetween(3000.0, 5000.0);
            doReturn(true).when(customer).isAgeLowerThan(30);
            doReturn(true).when(customer).isFromLocation("SP");

            // Then
            assertTrue(loan.isGuaranteedLoanAvailable());
        }
    }

    @Nested
    class isConsignmentLoanAvailable {
        @Test
        public void shouldBeAvailableWhenIncomeIsEqualOrHigherThan5k() {
            // Given
            doReturn(true).when(customer).isIncomeEqualOrHigherThan(5000.0);

            // Then
            assertTrue(loan.isConsignmentLoanAvailable());
        }

        @Test
        public void shouldNotBeAvailableWhenIncomeIsEqualTo4k() {
            // Given
            doReturn(false).when(customer).isIncomeEqualOrHigherThan(5000.0);

            // Then
            assertFalse(loan.isConsignmentLoanAvailable());
        }

    }

    @Nested
    class getPersonalLoanInterestRate {
        @Test
        public void shouldTheInterestRateBe4() {
            // Given
            doReturn(true).when(customer).isIncomeEqualOrLowerThan(3000.0);

            // Then
            assertEquals(4.0, loan.getPersonalLoanInterestRate());
        }

        @Test
        public void shouldThrowAnExceptionWhenIsNotAvailable() {
            // Given
            doReturn(false).when(customer).isIncomeEqualOrLowerThan(3000.0);

            // Then
            assertThrows(LoanNotAvailableException.class, () -> loan.getPersonalLoanInterestRate());
        }
    }

    @Nested
    class getConsignmentLoanInterestRate {
        @Test
        public void shouldTheInterestRateBe2() {
            // Given
            doReturn(true).when(customer).isIncomeEqualOrHigherThan(5000.0);

            // Then
            assertEquals(2.0, loan.getConsignmentLoanInterestRate());
        }

        @Test
        public void shouldThrowAnExceptionWhenIsNotAvailable() {
            // Given
            doReturn(false).when(customer).isIncomeEqualOrHigherThan(5000.0);

            // Then
            assertThrows(LoanNotAvailableException.class, () -> loan.getConsignmentLoanInterestRate());
        }
    }

    @Nested
    class getGuaranteedLoanInterestRatee {
        @Test
        public void shouldTheInterestRateBe3() {
            // Given
            doReturn(true).when(customer).isIncomeEqualOrLowerThan(3000.0);

            // Then
            assertEquals(3.0, loan.getGuaranteedLoanInterestRate());
        }

        @Test
        public void shouldThrowAnExceptionWhenIsNotAvailable() {
            // Given
            doReturn(false).when(customer).isIncomeEqualOrLowerThan(3000.0);

            // Then
            assertThrows(LoanNotAvailableException.class, () -> loan.getGuaranteedLoanInterestRate());
        }
    }
}