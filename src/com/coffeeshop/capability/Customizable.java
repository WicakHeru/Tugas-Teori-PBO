/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.coffeeshop.capability;

/**
 * Kontrak perilaku (can-do) bagi produk yang mendukung kustomisasi ukuran dan tingkat gula.
 */
public interface Customizable {
    void applyCustomization(String size, String sugarLevel);

    String getCustomizationSummary();
}

