/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.coffeeshop.strategy;

/**
 * Concrete Strategy: penyeduhan menggunakan mesin espresso bertekanan.
 */
public class EspressoStrategy implements BrewingStrategy {
    @Override
    public String brew(String beverageName, String size) {
        // TODO: Susun langkah ekstraksi espresso sesuai ukuran
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getMethodName() {
        return "ESPRESSO";
    }
}

