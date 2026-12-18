/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.coffeeshop.controller;

import com.coffeeshop.exception.InsufficientStockException;
import com.coffeeshop.model.MenuItem;
import com.coffeeshop.model.Order;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Pengelola utama coffee shop: menyimpan katalog menu dan riwayat pesanan.
 */
public class CoffeeShop {
    private final String shopName;
    private final List<MenuItem> menuCatalog;
    private final List<Order> orderHistory;
    private int orderCounter;

    public CoffeeShop(String shopName) {
        this.shopName = shopName;
        this.menuCatalog = new ArrayList<>();
        this.orderHistory = new ArrayList<>();
        this.orderCounter = 0;
    }

    public String getShopName() {
        return shopName;
    }

    public void addMenuItem(MenuItem item) {
        // TODO: Validasi item != null dan itemId tidak duplikat, lalu tambahkan ke menuCatalog
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public MenuItem findMenuItem(String itemId) {
        // TODO: Cari MenuItem berdasarkan itemId; lempar IllegalArgumentException jika tidak ada
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public List<MenuItem> getMenuCatalog() {
        return Collections.unmodifiableList(menuCatalog);
    }

    public Order createOrder(String customerName, String cashierName) {
        // TODO: Generate orderId unik (ORD-001, dst.) dan buat objek Order baru
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void recordCompletedOrder(Order order) throws InsufficientStockException {
        // TODO: Sinkronkan pengurangan stok katalog bila perlu dan simpan order ke orderHistory
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public List<Order> getOrderHistory() {
        return Collections.unmodifiableList(orderHistory);
    }
}
