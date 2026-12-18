/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.coffeeshop.model;

import com.coffeeshop.capability.PrintableReceipt;
import com.coffeeshop.exception.InsufficientPaymentException;
import com.coffeeshop.exception.InsufficientStockException;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Transaksi pesanan pelanggan: keranjang item, perhitungan total, checkout, persiapan, dan struk.
 */
public class Order implements PrintableReceipt {
    private final String orderId;
    private final String customerName;
    private final String cashierName;
    private final Map<MenuItem, Integer> items;
    private String status;
    private Payment payment;
    private final LocalDateTime createdAt;

    public Order(String orderId, String customerName, String cashierName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.cashierName = cashierName;
        this.items = new LinkedHashMap<>();
        this.status = "CREATED";
        this.payment = null;
        this.createdAt = LocalDateTime.now();
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCashierName() {
        return cashierName;
    }

    public String getStatus() {
        return status;
    }

    public Payment getPayment() {
        return payment;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Map<MenuItem, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }

    public void addItem(MenuItem item, int quantity) throws InsufficientStockException {
        // TODO: Validasi status CREATED, quantity > 0, stok cukup; lalu tambahkan ke items
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public double calculateTotal() {
        // TODO: Jumlahkan calculateSubtotal() seluruh item secara polimorfik
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public double checkout(Payment payment, double amountPaid)
            throws InsufficientPaymentException, InsufficientStockException {
        // TODO: Validasi keranjang & stok, panggil payment.processPayment(), kurangi stok, ubah status PAID
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public List<String> prepareOrder(String baristaName) {
        // TODO: Pastikan status PAID, panggil item.prepare() tiap item (polimorfik), ubah status READY
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String generateReceipt() {
        // TODO: Susun teks struk pesanan beserta metode pembayaran dan kembalian
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
