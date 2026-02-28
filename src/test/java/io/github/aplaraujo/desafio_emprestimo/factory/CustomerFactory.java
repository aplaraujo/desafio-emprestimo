package io.github.aplaraujo.desafio_emprestimo.factory;

import io.github.aplaraujo.desafio_emprestimo.infrastructure.entity.Customer;

public class CustomerFactory {
    public static Customer build() {
        return new Customer(25, "863.483.913-37", "Lorenzo Filipe Filipe Ramos", 5000.0, "SP");
    }

    public static Customer build(String location) {
        return new Customer(25, "863.483.913-37", "Lorenzo Filipe Filipe Ramos", 5000.0, location);
    }

    public static Customer build(int age) {
        return new Customer(age, "863.483.913-37", "Lorenzo Filipe Filipe Ramos", 5000.0, "SP");
    }

    public static Customer build(Double income) {
        return new Customer(25, "863.483.913-37", "Lorenzo Filipe Filipe Ramos", income, "SP");
    }
}
