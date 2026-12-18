/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.coffeeshop.capability;

/**
 * Kontrak perilaku (can-do) bagi entitas yang dapat mencetak struk transaksi.
 */
public interface PrintableReceipt {
    String generateReceipt();
}
