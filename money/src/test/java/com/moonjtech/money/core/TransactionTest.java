package com.moonjtech.money.core;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

public class TransactionTest {
    @Test
    void enter_higherThanZero_pass(){
        Transaction transaction=new Transaction(LocalDate.of(2026, 12, 04), "Salary", 1, Direction.IN, PaymentMethod.BANK, "Salary");
        assertEquals(1, transaction.amountSen());
    }
    @Test
    void enter_lowerThanOne_fail(){
        assertThrows(IllegalArgumentException.class, 
            () -> new Transaction(LocalDate.of(2026, 12, 4), "Salary", 0, Direction.IN, PaymentMethod.BANK, "Salary")
        );
    }
    @Test
    void enter_lowerThanZero_fail(){
        assertThrows(IllegalArgumentException.class, 
            () -> new Transaction(LocalDate.of(2026, 12, 4), "Salary", -1, Direction.IN, PaymentMethod.BANK, "Salary")
        );
    }
    @Test
    void enter_higherThanOne_pass(){
        Transaction transaction=new Transaction(LocalDate.of(2026, 12, 04), "Salary", 2, Direction.IN, PaymentMethod.BANK, "Salary");
        assertEquals(2, transaction.amountSen());
    }
    @Test
    void enter_null_fail(){
        assertThrows(IllegalArgumentException.class, 
            () -> new Transaction(null, "Salary", -1, Direction.IN, PaymentMethod.BANK, "Salary")
        );
    }
}
