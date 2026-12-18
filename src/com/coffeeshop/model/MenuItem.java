/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.coffeeshop.model;

import com.coffeeshop.exception.InsufficientStockException;

/**
 * Abstract class induk bagi seluruh produk menu coffee shop (Beverage dan Food).
 */
public abstract class MenuItem {
    private final String itemId;
    private String name;
    private double basePrice;
    private int stock;

    public MenuItem(String itemId, String name, double basePrice, int stock) {
        this.itemId = itemId;
        this.name = name;
        this.basePrice = basePrice;
        this.stock = stock;
    }

    public String getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        // TODO: Validasi nama tidak null/kosong di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        // TODO: Validasi basePrice > 0 di Praktikum
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public int getStock() {
        return stock;
    }

    public void restock(int quantity) {
        // TODO: Validasi quantity > 0 lalu tambahkan ke stock
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void reduceStock(int quantity) throws InsufficientStockException {
        // TODO: Validasi stok mencukupi; lempar InsufficientStockException jika kurang
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public double calculateSubtotal(int quantity) {
        // TODO: Hitung calculatePrice() * quantity
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public abstract double calculatePrice();

    public abstract String prepare();

    public abstract MenuItem copy();
}

