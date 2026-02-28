package io.github.aplaraujo.desafio_emprestimo.infrastructure.entity;

import io.github.aplaraujo.desafio_emprestimo.factory.CustomerFactory;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CustomerTest {

    @Nested
    class isIncomeEqualOrLowerThan {
        @Test
        public void shouldBeTrueWhenIncomeIsEqual() {
            // Given
            var customer = CustomerFactory.build(5000.0);

            // When
            assertTrue(customer.isIncomeEqualOrLowerThan(5000.0));

        }

        @Test
        public void shouldBeTrueWhenIncomeIsLowerThan() {
            // Given
            var customer = CustomerFactory.build(5000.0);

            // When
            assertTrue(customer.isIncomeEqualOrLowerThan(9000.0));

        }

        @Test
        public void shouldBeFalseWhenIncomeIsHigherThanValue() {
            // Given
            var customer = CustomerFactory.build(5000.0);

            // When
            assertFalse(customer.isIncomeEqualOrLowerThan(3000.0));

        }
    }

    @Nested
    class isIncomeEqualOrHigherThan {
        @Test
        public void shouldBeTrueWhenIncomeIsEqual() {
            // Given
            var customer = CustomerFactory.build(5000.0);

            // When
            assertTrue(customer.isIncomeEqualOrHigherThan(5000.0));

        }

        @Test
        public void shouldBeTrueWhenIncomeIsHigherThan() {
            // Given
            var customer = CustomerFactory.build(5000.0);

            // When
            assertTrue(customer.isIncomeEqualOrHigherThan(3000.0));

        }

        @Test
        public void shouldBeFalseWhenIncomeIsLowerThanValue() {
            // Given
            var customer = CustomerFactory.build(5000.0);

            // When
            assertFalse(customer.isIncomeEqualOrHigherThan(8000.0));

        }
    }

    @Nested
    class isIncomeBetween {
        @Test
        public void shouldBeTrueWhenIncomeIsBetween() {
            // Given
            var customer = CustomerFactory.build(5000.0);

            // When
            assertTrue(customer.isIncomeBetween(3000.0, 8000.0));

        }

        @Test
        public void shouldBeTrueWhenIncomeIsEqualToMinValue() {
            // Given
            var customer = CustomerFactory.build(5000.0);

            // When
            assertTrue(customer.isIncomeBetween(5000.0, 8000.0));

        }

        @Test
        public void shouldBeTrueWhenIncomeIsEqualToMaxValue() {
            // Given
            var customer = CustomerFactory.build(8000.0);

            // When
            assertTrue(customer.isIncomeBetween(5000.0, 8000.0));

        }

        @Test
        public void shouldBeFalseWhenIncomeIsNotBetween() {
            // Given
            var customer = CustomerFactory.build(5000.0);

            // When
            assertFalse(customer.isIncomeBetween(3000.0, 4500.0));

        }

    }

    @Nested
    class isAgeLowerThan {
        @Test
        public void shouldBeTrueWhenAgeIsLowerThan() {
            // Given
            var customer = CustomerFactory.build(25);

            // When
            assertTrue(customer.isAgeLowerThan(30));
        }

        @Test
        public void shouldBeFalseWhenAgeIsNotLowerThan() {
            // Given
            var customer = CustomerFactory.build(25);

            // When
            assertFalse(customer.isAgeLowerThan(22));
        }

        @Test
        public void shouldBeFalseWhenAgeIsEqualToValue() {
            // Given
            var customer = CustomerFactory.build(25);

            // When
            assertFalse(customer.isAgeLowerThan(25));
        }
    }

    @Nested
    class isFromLocation {
        @Test
        public void shouldBeTrueWhenLocationIsTheSame() {
            // Given
            var customer = CustomerFactory.build("SP");

            // When
            assertTrue(customer.isFromLocation("SP"));
        }

        @Test
        public void shouldBeFalseWhenLocationIsNotTheSame() {
            // Given
            var customer = CustomerFactory.build("SP");

            // When
            assertFalse(customer.isFromLocation("RS"));
        }
    }


}