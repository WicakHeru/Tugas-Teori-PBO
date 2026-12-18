/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.coffeeshop.strategy;

/**
 * Strategy Pattern: kontrak algoritma metode penyeduhan minuman kopi.
 */
public interface BrewingStrategy {
    String brew(String beverageName, String size);

    String getMethodName();
}

