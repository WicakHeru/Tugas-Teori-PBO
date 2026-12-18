/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.coffeeshop.model;

import com.coffeeshop.capability.Customizable;
import com.coffeeshop.strategy.BrewingStrategy;

/**
 */
public class Beverage extends MenuItem implements Customizable {
    private BrewingStrategy brewingStrategy;
    private String size;
    private String sugarLevel;

    public Beverage(String itemId, String name, double basePrice, int stock,
                    BrewingStrategy brewingStrategy) {
        super(itemId, name, basePrice, stock);
        this.brewingStrategy = brewingStrategy;
        this.size = "MEDIUM";
        this.sugarLevel = "NORMAL";
    }

    public BrewingStrategy getBrewingStrategy() {
        return brewingStrategy;
    }

    public void setBrewingStrategy(BrewingStrategy brewingStrategy) {
        // TODO: Tolak strategi null lalu ganti strategi penyeduhan
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public String getSize() {
        return size;
    }

    public String getSugarLevel() {
        return sugarLevel;
    }

    @Override
    public void applyCustomization(String size, String sugarLevel) {
        // TODO: Validasi ukuran (SMALL/MEDIUM/LARGE) dan gula (NONE/LESS/NORMAL/EXTRA)
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getCustomizationSummary() {
        return "Ukuran: " + size + ", Gula: " + sugarLevel;
    }

    @Override
    public double calculatePrice() {
        // TODO: Hitung basePrice + biaya tambahan berdasarkan ukuran
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String prepare() {
        // TODO: Delegasikan penyeduhan ke brewingStrategy.brew(getName(), size)
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public MenuItem copy() {
        // TODO: Buat salinan Beverage agar kustomisasi pesanan tidak mengubah katalog
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}

