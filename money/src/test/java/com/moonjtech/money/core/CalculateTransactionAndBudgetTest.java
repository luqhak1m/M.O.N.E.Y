package com.moonjtech.money.core;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class CalculateTransactionAndBudgetTest {
    
    @Test
    public void return_december_transactions(){
        List<Transaction> transactions=new ArrayList<>();
        
        Transaction transaction1 = new Transaction(LocalDate.of(2026, 10, 1), "Breakfast", 1200, Direction.OUT, PaymentMethod.CASH, "Food");
        Transaction transaction2 = new Transaction(LocalDate.of(2026, 11, 4), "Breakfast", 5000, Direction.OUT, PaymentMethod.CASH, "One-off");
        Transaction transaction3 = new Transaction(LocalDate.of(2026, 11, 10), "Rent", 75000, Direction.OUT, PaymentMethod.CASH, "Rent");
        Transaction transaction4 = new Transaction(LocalDate.of(2026, 11, 30), "Breakfast", 1000, Direction.OUT, PaymentMethod.CASH, "Food");
        Transaction transaction5 = new Transaction(LocalDate.of(2026, 12, 15), "Lunch", 500, Direction.OUT, PaymentMethod.CASH, "Food");
        Transaction transaction6 = new Transaction(LocalDate.of(2026, 12, 15), "Lunch", 1200, Direction.IN, PaymentMethod.CASH, "Food");
        Transaction transaction7 = new Transaction(LocalDate.of(2026, 12, 17), "Minyak", 6000, Direction.IN, PaymentMethod.CASH, "Minyak");
        Transaction transaction8 = new Transaction(LocalDate.of(2026, 12, 19), "Dinner", 1200, Direction.OUT, PaymentMethod.CASH, "Food");

        transactions.add(transaction1);
        transactions.add(transaction2);
        transactions.add(transaction3);
        transactions.add(transaction4);
        transactions.add(transaction5);
        transactions.add(transaction6);
        transactions.add(transaction7);
        transactions.add(transaction8);

        List<Transaction> budgetResult=CalculateTransactionAndBudget.getTransactionsByCategoryAndMonth(transactions, "Food".toLowerCase(), 12, 2026);
        assertEquals(List.of(transaction5, transaction6, transaction8), budgetResult);
    }

}
