/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.coffeeshop.model;

/**
 * Produk makanan/pastry. Sengaja tidak mengimplementasikan Customizable
 * untuk mendemonstrasikan pemisahan kontrak interface (can-do).
 */
public class Food extends MenuItem {
    private final boolean heatingRequired;

    public Food(String itemId, String name, double basePrice, int stock, boolean heatingRequired) {
        super(itemId, name, basePrice, stock);
        this.heatingRequired = heatingRequired;
    }

    public boolean isHeatingRequired() {
        return heatingRequired;
    }

    @Override
    public double calculatePrice() {
        // TODO: Kembalikan harga jual makanan (getBasePrice())
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String prepare() {
        // TODO: Panaskan jika heatingRequired == true, lalu sajikan
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public MenuItem copy() {
        // TODO: Buat salinan Food untuk baris pesanan
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
