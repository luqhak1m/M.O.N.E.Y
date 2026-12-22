package com.moonjtech.money.core;
import java.time.LocalDate;

public record Transaction(LocalDate date, String name, long amountSen, Direction direction, PaymentMethod paymentMethod, String category) {}
