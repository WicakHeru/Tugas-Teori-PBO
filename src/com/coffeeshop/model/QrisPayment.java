/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.coffeeshop.model;

import com.coffeeshop.exception.InsufficientPaymentException;

/**
 * Implementasi simulasi pembayaran non-tunai melalui QRIS.
 */
public class QrisPayment extends Payment {
    public QrisPayment(double amountDue) {
        super(amountDue);
    }

    @Override
    public double processPayment(double amountPaid) throws InsufficientPaymentException {
        // TODO: Validasi nominal pembayaran QRIS dan catat hasil pembayaran
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getMethodName() {
        return "QRIS";
    }

    @Override
    public String getInstruction() {
        return "Tampilkan kode QRIS dan konfirmasi pembayaran berhasil.";
    }
}
