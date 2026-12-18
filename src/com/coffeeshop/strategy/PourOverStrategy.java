/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.coffeeshop.strategy;

/**
 * Concrete Strategy: penyeduhan manual dengan metode pour over (V60).
 */
public class PourOverStrategy implements BrewingStrategy {
    @Override
    public String brew(String beverageName, String size) {
        // TODO: Susun langkah bloom dan penuangan bertahap pour over
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getMethodName() {
        return "POUR_OVER";
    }
}

