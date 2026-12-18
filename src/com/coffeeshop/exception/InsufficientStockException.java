/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.coffeeshop.exception;

/**
 * Dilempar saat jumlah pesanan melebihi stok produk yang tersedia.
 */
public class InsufficientStockException extends Exception {
    private static final long serialVersionUID = 1L;

    private final String itemName;
    private final int requested;
    private final int available;

    public InsufficientStockException(String message, String itemName, int requested, int available) {
        super(message);
        this.itemName = itemName;
        this.requested = requested;
        this.available = available;
    }

    public String getItemName() {
        return itemName;
    }

    public int getRequested() {
        return requested;
    }

    public int getAvailable() {
        return available;
    }
}

