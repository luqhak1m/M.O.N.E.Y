package com.moonjtech.money.core;
import java.time.LocalDate;
import java.util.Objects;

public record Transaction(LocalDate date, String name, long amountSen, Direction direction, PaymentMethod paymentMethod, String category) {
    public Transaction{
        if(amountSen < 1){
            throw new IllegalArgumentException("Amount cannot be lower than 1");
        }

        Objects.requireNonNull(date, "date");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(direction, "direction");
        Objects.requireNonNull(paymentMethod, "paymentMethod");
        Objects.requireNonNull(category, "category");
    }

    public void calculateTransaction(){
        // 
    }
}
