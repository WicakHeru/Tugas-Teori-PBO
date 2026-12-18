/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.coffeeshop.model;

import com.coffeeshop.exception.InsufficientPaymentException;

/**
 * Abstract class induk metode pembayaran (CashPayment dan QrisPayment).
 */
public abstract class Payment {
    private final double amountDue;
    private double amountPaid;
    private double changeAmount;

    public Payment(double amountDue) {
        this.amountDue = amountDue;
        this.amountPaid = 0;
        this.changeAmount = 0;
    }

    public double getAmountDue() {
        return amountDue;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public double getChangeAmount() {
        return changeAmount;
    }

    protected void validateAmount(double amountPaid) throws InsufficientPaymentException {
        // TODO: Tolak amountPaid <= 0 atau amountPaid < amountDue dengan InsufficientPaymentException
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    protected void recordResult(double amountPaid, double changeAmount) {
        this.amountPaid = amountPaid;
        this.changeAmount = changeAmount;
    }

    public abstract double processPayment(double amountPaid) throws InsufficientPaymentException;

    public abstract String getMethodName();

    public abstract String getInstruction();
}

