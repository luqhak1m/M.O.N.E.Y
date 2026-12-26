package com.moonjtech.money.core;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class CalculateTransactionAndBudget {
    private CalculateTransactionAndBudget(){
        throw new UnsupportedOperationException("Cannot create an instance of a utility class");
    }

    public static List<Transaction> getTransactionsByCategoryAndMonth(List<Transaction> transactions, String category, int month, int year){
        List<Transaction> categorizedTransactions=new ArrayList<>();

        for(Transaction transaction:transactions){
            if(transaction.category().equalsIgnoreCase(category) && transaction.date().getYear()==year && transaction.date().getMonthValue()==month){
                categorizedTransactions.add(transaction);
            }
        }

        return categorizedTransactions;
    }
}
