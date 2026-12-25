package com.moonjtech.money.core;
import java.time.YearMonth;

public class Budget {
    String category; // food, rent, parking, etc
    YearMonth month; // minusMonth(1) so the carried in can just check current.month-1
    long allocated; // amount budgeted for this 
    long carriedIn; // amount carried in from lasst month
    long amountAfterCarriedIn; // total amount after adding the carried in
    long paid; // amount paid so far
    long leftToPay; // amount left to pay (amountAfterCarriedIn-paid)

    public Budget(
        String category,
        YearMonth month,
        int allocated
    ){
        this.category=category;
        this.month=month;
        this.allocated=allocated;
    } 

    public void setAllocated(int allocated){
        this.allocated=allocated;
    }
    public long getAllocated(){
        return this.allocated;
    }
}
