/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.coffeeshop.exception;

/**
 * Dilempar saat nominal pembayaran lebih kecil daripada total tagihan pesanan.
 */
public class InsufficientPaymentException extends Exception {
    private static final long serialVersionUID = 1L;

    private final double shortage;

    public InsufficientPaymentException(String message, double shortage) {
        super(message);
        this.shortage = shortage;
    }

    public double getShortage() {
        return shortage;
    }
}
