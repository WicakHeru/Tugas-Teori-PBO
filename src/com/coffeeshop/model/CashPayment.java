/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.coffeeshop.model;

import com.coffeeshop.exception.InsufficientPaymentException;

/**
 * Implementasi pembayaran tunai beserta perhitungan uang kembalian.
 */
public class CashPayment extends Payment {
    public CashPayment(double amountDue) {
        super(amountDue);
    }

    @Override
    public double processPayment(double amountPaid) throws InsufficientPaymentException {
        // TODO: Validasi nominal dan hitung kembalian (amountPaid - getAmountDue())
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getMethodName() {
        return "TUNAI";
    }

    @Override
    public String getInstruction() {
        return "Terima uang tunai dari pelanggan dan serahkan kembalian.";
    }
}
